package com.example.utilizeremulator.controller;

import com.example.utilizeremulator.model.*;
import com.example.utilizeremulator.servises.UtilizeService;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.*;
import java.util.UUID;

import static spark.Spark.*;

public class UtilizerController {
    private final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .excludeFieldsWithModifiers(java.lang.reflect.Modifier.TRANSIENT)
            .create();
    private final UtilizeService utilizeService = UtilizeService.getInstance();

    public void setupRoutes() {
        // CORS заголовки
        before((request, response) -> {
            response.header("Access-Control-Allow-Origin", "*");
            response.header("Access-Control-Request-Method", "GET,POST,PUT,DELETE,OPTIONS");
            response.header("Access-Control-Allow-Headers", "*");
            response.type("application/json; charset=utf-8");
        });

        options("/*", (request, response) -> "OK");

        // Получение списка всех утилизаторов
        get("/api/utilizers", (request, response) -> {
            try {
                Map<String, UtilizerState> utilizers = utilizeService.getAllUtilizers();
                return gson.toJson(utilizers);
            } catch (Exception e) {
                response.status(400);
                return gson.toJson(Map.of("error", e.getMessage()));
            }
        });

        // Запуск процесса утилизации (новый формат для нескольких услуг)
        post("/api/utilizer/:name", (request, response) -> {
            try {
                String utilizerName = request.params(":name");

                // Десериализуем JSON в Map
                Type type = new TypeToken<Map<String, Object>>(){}.getType();
                Map<String, Object> requestData = gson.fromJson(request.body(), type);

                // Получаем информацию о клиенте и услугах
                String clientId = (String) requestData.getOrDefault("client", "");

                // Преобразуем services в список
                List<Map<String, Object>> services = new ArrayList<>();
                Object servicesObj = requestData.get("services");

                if (servicesObj instanceof List) {
                    services = (List<Map<String, Object>>) servicesObj;
                } else if (servicesObj instanceof Map) {
                    // Если передана одна услуга
                    Map<String, Object> singleService = (Map<String, Object>) servicesObj;
                    services.add(singleService);
                }

                List<Map<String, Object>> results = new ArrayList<>();

                for (Map<String, Object> service : services) {
                    String serviceCode = String.valueOf(service.getOrDefault("serviceCode", ""));

                    // Определяем тип процесса по коду услуги
                    ProcessType processType = ProcessType.fromServiceCode(serviceCode);

                    // Создаем ProcessRequest
                    ProcessRequest processRequest = new ProcessRequest();
                    processRequest.setId(UUID.randomUUID().toString());
                    processRequest.setUtilizerName(utilizerName);
                    processRequest.setOrderId(((Number) requestData.getOrDefault("orderId", 0)).intValue());
                    processRequest.setOrderNumber((String) requestData.getOrDefault("orderNumber", "ORDER-" + System.currentTimeMillis()));
                    processRequest.setServiceId(((Number) service.getOrDefault("serviceId", 0)).intValue());
                    processRequest.setServiceCode(serviceCode);
                    processRequest.setServiceName((String) service.getOrDefault("serviceName", "Услуга " + serviceCode));
                    processRequest.setResearcherId(((Number) requestData.getOrDefault("researcherId", 0)).intValue());
                    processRequest.setResearcherName((String) requestData.getOrDefault("researcherName", "Лаборант"));
                    processRequest.setProcessType(processType.name());

                    // Проверяем, может ли утилизатор выполнить эту услугу
                    if (!utilizeService.canHandleService(utilizerName, serviceCode)) {
                        response.status(400);
                        return gson.toJson(Map.of(
                                "error", "Утилизатор " + utilizerName + " не поддерживает услугу с кодом " + serviceCode
                        ));
                    }

                    // Запускаем процесс
                    String processId = utilizeService.startProcess(utilizerName, processRequest);

                    results.add(Map.of(
                            "serviceCode", serviceCode,
                            "processId", processId,
                            "status", "started"
                    ));
                }

                return gson.toJson(Map.of(
                        "client", clientId,
                        "utilizer", utilizerName,
                        "services", results,
                        "message", "Процессы утилизации запущены"
                ));

            } catch (Exception e) {
                e.printStackTrace();
                response.status(400);
                return gson.toJson(Map.of(
                        "error", "Ошибка при запуске процесса",
                        "message", e.getMessage()
                ));
            }
        });

        // Получение статуса процесса
        get("/api/utilizer/:name/status/:id", (request, response) -> {
            try {
                String processId = request.params(":id");
                String utilizerName = request.params(":name");

                ProcessStatus status = utilizeService.getProcessStatus(processId);
                if (status == null) {
                    response.status(404);
                    return gson.toJson(Map.of("error", "Процесс не найден"));
                }

                return gson.toJson(status);

            } catch (Exception e) {
                response.status(400);
                return gson.toJson(Map.of("error", e.getMessage()));
            }
        });

        // Получение емкости утилизатора
        get("/api/utilizer/:name/capacity", (request, response) -> {
            try {
                String utilizerName = request.params(":name");

                UtilizerCapacity capacity = utilizeService.getUtilizerCapacity(utilizerName);
                if (capacity == null) {
                    response.status(404);
                    return gson.toJson(Map.of("error", "Утилизатор не найден"));
                }

                return gson.toJson(capacity);

            } catch (Exception e) {
                response.status(400);
                return gson.toJson(Map.of("error", e.getMessage()));
            }
        });

        // Health check
        get("/api/health", (req, res) -> {
            return gson.toJson(Map.of(
                    "status", "Эмулятор утилизатора работает",
                    "version", "1.0",
                    "timestamp", System.currentTimeMillis(),
                    "activeProcesses", utilizeService.getActiveProcessesCount()
            ));
        });

        // Получение результатов процесса
        get("/api/utilizer/:name/results/:id", (request, response) -> {
            try {
                String processId = request.params(":id");
                String utilizerName = request.params(":name");

                ProcessResult result = utilizeService.getProcessResults(processId);
                if (result == null) {
                    response.status(404);
                    return gson.toJson(Map.of("error", "Результаты не найдены"));
                }

                return gson.toJson(result);

            } catch (Exception e) {
                response.status(400);
                return gson.toJson(Map.of("error", e.getMessage()));
            }
        });

        // Одобрение результатов
        post("/api/utilizer/:name/approve/:id", (request, response) -> {
            try {
                String processId = request.params(":id");
                String utilizerName = request.params(":name");

                Map<String, Object> requestData = gson.fromJson(request.body(), Map.class);
                ApprovalRequest approval = new ApprovalRequest(
                        (String) requestData.get("approverName"),
                        (String) requestData.get("notes")
                );

                boolean success = utilizeService.approveResults(processId, approval);

                if (success) {
                    return gson.toJson(Map.of(
                            "status", "approved",
                            "message", "Результаты успешно одобрены"
                    ));
                } else {
                    response.status(404);
                    return gson.toJson(Map.of("error", "Процесс не найден"));
                }

            } catch (Exception e) {
                response.status(400);
                return gson.toJson(Map.of("error", e.getMessage()));
            }
        });

        // Отклонение результатов
        post("/api/utilizer/:name/reject/:id", (request, response) -> {
            try {
                String processId = request.params(":id");
                String utilizerName = request.params(":name");

                Map<String, Object> requestData = gson.fromJson(request.body(), Map.class);
                RejectionRequest rejection = new RejectionRequest(
                        (String) requestData.get("reason"),
                        (String) requestData.get("reviewerName")
                );

                boolean success = utilizeService.rejectResults(processId, rejection);

                if (success) {
                    return gson.toJson(Map.of(
                            "status", "rejected",
                            "message", "Результаты отклонены"
                    ));
                } else {
                    response.status(404);
                    return gson.toJson(Map.of("error", "Процесс не найден"));
                }

            } catch (Exception e) {
                response.status(400);
                return gson.toJson(Map.of("error", e.getMessage()));
            }
        });

        // Получение истории процессов
        get("/api/utilizer/:name/history", (request, response) -> {
            try {
                String utilizerName = request.params(":name");
                List<ProcessRecord> history = utilizeService.getProcessHistory(utilizerName);

                return gson.toJson(history);

            } catch (Exception e) {
                response.status(400);
                return gson.toJson(Map.of("error", e.getMessage()));
            }
        });

        // Получение незавершенных услуг для утилизатора
        get("/api/utilizer/:name/pending", (request, response) -> {
            try {
                String utilizerName = request.params(":name");

                // В реальной системе здесь нужно получать из БД
                // Для примера возвращаем пустой список
                List<Map<String, Object>> pendingServices = new ArrayList<>();

                return gson.toJson(Map.of(
                        "utilizer", utilizerName,
                        "pendingServices", pendingServices
                ));

            } catch (Exception e) {
                response.status(400);
                return gson.toJson(Map.of("error", e.getMessage()));
            }
        });
        // Добавьте в метод setupRoutes() класса UtilizerController
        get("/api/utilizer/:name/capacity", (request, response) -> {
            try {
                String utilizerName = request.params(":name");
                UtilizerCapacity capacity = utilizeService.getUtilizerCapacity(utilizerName);

                if (capacity == null) {
                    response.status(404);
                    return gson.toJson(Map.of("error", "Утилизатор не найден: " + utilizerName));
                }

                // Определяем цвет статуса на основе доступности
                if (capacity.getAvailableSlots() <= 0) {
                    capacity.setStatusColor("RED");
                } else if (capacity.getCurrentLoad() == 0) {
                    capacity.setStatusColor("GREEN");
                } else {
                    capacity.setStatusColor("YELLOW");
                }

                return gson.toJson(capacity);

            } catch (Exception e) {
                response.status(400);
                return gson.toJson(Map.of("error", e.getMessage()));
            }
        });
    }
}