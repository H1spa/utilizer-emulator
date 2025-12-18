package com.example.utilizeremulator.servises;

import com.example.utilizeremulator.model.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class UtilizeService {
    private static UtilizeService instance;
    private final Map<String, UtilizerState> utilizers = new ConcurrentHashMap<>();
    private final Map<String, ProcessRequest> activeProcesses = new ConcurrentHashMap<>();
    private final Map<String, ProcessResult> processResults = new ConcurrentHashMap<>();
    private final Map<String, Future<ProcessResult>> processFutures = new ConcurrentHashMap<>();
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(10);
    private final ExecutorService processExecutor = Executors.newCachedThreadPool();
    private final Logger logger = LoggerFactory.getLogger(UtilizeService.class);

    // База данных для хранения результатов (in-memory для примера)
    private final Map<String, List<ProcessRecord>> processDatabase = new ConcurrentHashMap<>();

    private UtilizeService() {
        initializeUtilizers();
        recoverState();
    }

    public static synchronized UtilizeService getInstance() {
        if (instance == null) {
            instance = new UtilizeService();
        }
        return instance;
    }

    private void initializeUtilizers() {
        // Эко-Сервис - утилизатор для электронных и химических отходов
        UtilizerState ecoService = new UtilizerState();
        ecoService.setName("Эко-Сервис");
        ecoService.setDescription("Утилизатор для электронных и химических отходов");
        ecoService.setCapacity(3);
        ecoService.setCurrentLoad(0);
        ecoService.setStatus("available");
        ecoService.setIpAddress("192.168.1.100");
        ecoService.setPort(5000);

        // Услуги для Эко-Сервис (взято из таблицы service_utilizers)
        ecoService.setAvailableServices(Arrays.asList(
                "619", "311", "258", "176", "543", "557", "415", "323", "346", "659"
        ));

        utilizers.put("Эко-Сервис", ecoService);
        logger.info("Инициализирован утилизатор: Эко-Сервис");

        // Мед-Утиль - утилизатор для биологических и медицинских отходов
        UtilizerState medUtil = new UtilizerState();
        medUtil.setName("Мед-Утиль");
        medUtil.setDescription("Утилизатор для биологических и медицинских отходов");
        medUtil.setCapacity(2);
        medUtil.setCurrentLoad(0);
        medUtil.setStatus("available");
        medUtil.setIpAddress("192.168.1.101");
        medUtil.setPort(5000);

        // Услуги для Мед-Утиль (взято из таблицы service_utilizers)
        medUtil.setAvailableServices(Arrays.asList(
                "619", "548", "258", "501", "229", "855", "659", "287"
        ));

        utilizers.put("Мед-Утиль", medUtil);
        logger.info("Инициализирован утилизатор: Мед-Утиль");

        // Пром-Рециклинг - утилизатор для промышленных отходов
        UtilizerState promRecycling = new UtilizerState();
        promRecycling.setName("Пром-Рециклинг");
        promRecycling.setDescription("Утилизатор для промышленных отходов");
        promRecycling.setCapacity(3);
        promRecycling.setCurrentLoad(0);
        promRecycling.setStatus("available");
        promRecycling.setIpAddress("192.168.1.102");
        promRecycling.setPort(5000);

        // Услуги для Пром-Рециклинг (взято из таблицы service_utilizers)
        promRecycling.setAvailableServices(Arrays.asList(
                "619", "311", "548", "176", "501", "543", "415", "836", "659", "797"
        ));

        utilizers.put("Пром-Рециклинг", promRecycling);
        logger.info("Инициализирован утилизатор: Пром-Рециклинг");
    }

    private void recoverState() {
        logger.info("Восстановление состояния после перезапуска...");
        // Здесь можно добавить логику загрузки незавершенных процессов из БД
        // Для простоты пока восстанавливаем только доступные утилизаторы
    }

    public boolean canHandleService(String utilizerName, String serviceCode) {
        UtilizerState utilizer = utilizers.get(utilizerName);
        if (utilizer == null || utilizer.getAvailableServices() == null) {
            return false;
        }
        return utilizer.getAvailableServices().contains(serviceCode);
    }

    public String startProcess(String utilizerName, ProcessRequest request) {
        logger.info("Запуск процесса утилизации для утилизатора: {}, услуга: {}",
                utilizerName, request.getServiceCode());

        UtilizerState utilizer = utilizers.get(utilizerName);
        if (utilizer == null) {
            throw new RuntimeException("Утилизатор не найден: " + utilizerName);
        }

        // Проверка возможности выполнения услуги на данном утилизаторе
        if (!canHandleService(utilizerName, request.getServiceCode())) {
            throw new RuntimeException("Утилизатор " + utilizerName +
                    " не может выполнить услугу с кодом " + request.getServiceCode());
        }

        // Проверка доступности утилизатора
        if (!utilizer.isAvailable()) {
            throw new RuntimeException("Утилизатор занят. Текущая загрузка: " +
                    utilizer.getCurrentLoad() + "/" + utilizer.getCapacity());
        }

        // Увеличиваем загрузку
        utilizer.setCurrentLoad(utilizer.getCurrentLoad() + 1);
        updateUtilizerStatus(utilizer);

        // Сохраняем процесс
        activeProcesses.put(request.getId(), request);

        // Запускаем симуляцию асинхронно
        Future<ProcessResult> future = processExecutor.submit(() -> {
            try {
                ProcessSimulator simulator = new ProcessSimulator();
                ProcessResult result = simulator.simulateProcess(request);

                // Сохраняем результаты
                processResults.put(request.getId(), result);

                // Сохраняем в базу данных
                saveProcessToDatabase(request, result);

                // Логируем завершение
                logger.info("Процесс завершен: {}, утилизатор: {}, услуга: {}",
                        request.getId(), utilizerName, request.getServiceCode());

                return result;
            } catch (Exception e) {
                logger.error("Ошибка при выполнении процесса {}: {}", request.getId(), e.getMessage());
                throw e;
            } finally {
                // Уменьшаем загрузку утилизатора
                utilizer.setCurrentLoad(utilizer.getCurrentLoad() - 1);
                updateUtilizerStatus(utilizer);

                // Удаляем из активных процессов
                activeProcesses.remove(request.getId());
                processFutures.remove(request.getId());
            }
        });

        processFutures.put(request.getId(), future);

        return request.getId();
    }

    private void saveProcessToDatabase(ProcessRequest request, ProcessResult result) {
        ProcessRecord record = new ProcessRecord();
        record.setProcessId(request.getId());
        record.setOrderId(request.getOrderId());
        record.setOrderNumber(request.getOrderNumber());
        record.setServiceCode(request.getServiceCode());
        record.setServiceName(request.getServiceName());
        record.setUtilizerName(request.getUtilizerName());
        record.setResearcherName(request.getResearcherName());
        record.setProcessType(request.getProcessType());
        record.setStartTime(LocalDateTime.now());
        record.setEndTime(LocalDateTime.now());

        // Сохраняем результаты измерений
        record.setDensity(result.getDensity());
        record.setDispersion(result.getDispersion());
        record.setMercuryConcentration(result.getMercuryConcentration());
        record.setCreosolConcentration(result.getCreosolConcentration());
        record.setPotassiumHydroxideConcentration(result.getPotassiumHydroxideConcentration());
        record.setHeavyMetalsConcentration(result.getHeavyMetalsConcentration());
        record.setHasDeviationWarning(result.isHasDeviationWarning());
        record.setAnomalyDescription(result.getAnomalyDescription());

        // Сохраняем в базу (in-memory для примера)
        processDatabase.computeIfAbsent(request.getUtilizerName(), k -> new ArrayList<>()).add(record);

        logger.info("Процесс сохранен в базе данных: {}", record.getProcessId());
    }

    public ProcessStatus getProcessStatus(String processId) {
        ProcessRequest request = activeProcesses.get(processId);
        if (request == null) {
            ProcessResult result = processResults.get(processId);
            if (result != null) {
                // Процесс завершен
                ProcessStatus status = new ProcessStatus();
                status.setProcessId(processId);
                status.setStatus("completed");
                status.setProgress(100);
                status.setEstimatedTimeRemaining("0 seconds");
                return status;
            }
            return null; // Процесс не найден
        }

        // Рассчитываем прогресс на основе времени выполнения
        long startTime = request.getStartTime().toEpochMilli();
        long currentTime = System.currentTimeMillis();
        long elapsed = currentTime - startTime;

        // Процесс длится 25-35 секунд, берем среднее 30
        int progress = (int) Math.min(100, (elapsed * 100) / 30000);

        ProcessStatus status = new ProcessStatus();
        status.setProcessId(processId);
        status.setStatus("running");
        status.setProgress(progress);

        // Расчет оставшегося времени
        long remaining = Math.max(0, 30000 - elapsed);
        status.setEstimatedTimeRemaining(remaining / 1000 + " seconds");

        // Определяем текущий шаг в зависимости от типа процесса
        String currentStep = getCurrentStep(progress, request.getProcessType());
        status.setCurrentStep(currentStep);

        return status;
    }

    private String getCurrentStep(int progress, String processType) {
        if (progress < 20) {
            return "Загрузка материала в утилизатор";
        } else if (progress < 40) {
            return "Подготовка и настройка системы";
        } else if (progress < 60) {
            switch (processType) {
                case "PROCESS_1":
                    return "Измельчение на бисерной мельнице";
                case "PROCESS_2":
                    return "Добавление ингибитора и снижение концентрации";
                case "PROCESS_3":
                    return "Закачка химических утилизаторов";
                default:
                    return "Основной процесс утилизации";
            }
        } else if (progress < 80) {
            switch (processType) {
                case "PROCESS_1":
                    return "Сжигание в инсинераторе";
                case "PROCESS_2":
                    return "Мониторинг снижения концентрации";
                case "PROCESS_3":
                    return "Исследование остаточных веществ";
                default:
                    return "Контроль процесса";
            }
        } else {
            return "Завершение процесса и замер показателей";
        }
    }

    public ProcessResult getProcessResults(String processId) {
        return processResults.get(processId);
    }

    public boolean approveResults(String processId, ApprovalRequest approval) {
        ProcessResult result = processResults.get(processId);
        if (result == null) {
            return false;
        }

        result.setApproved(true);
        result.setApprovalTime(System.currentTimeMillis());
        result.setApproverName(approval.getApproverName());
        result.setApproverNotes(approval.getNotes());

        // Обновляем статус в базе данных
        processDatabase.values().stream()
                .flatMap(List::stream)
                .filter(record -> record.getProcessId().equals(processId))
                .findFirst()
                .ifPresent(record -> {
                    record.setApproved(true);
                    record.setApproverName(approval.getApproverName());
                    record.setApprovalTime(LocalDateTime.now());
                });

        logger.info("Результаты процесса {} одобрены пользователем: {}",
                processId, approval.getApproverName());

        return true;
    }

    public boolean rejectResults(String processId, RejectionRequest rejection) {
        ProcessResult result = processResults.get(processId);
        if (result == null) {
            return false;
        }

        result.setApproved(false);
        result.setNeedsReview(true);
        result.setRejectionReason(rejection.getReason());

        // Обновляем статус в базе данных
        processDatabase.values().stream()
                .flatMap(List::stream)
                .filter(record -> record.getProcessId().equals(processId))
                .findFirst()
                .ifPresent(record -> {
                    record.setApproved(false);
                    record.setRejectionReason(rejection.getReason());
                });

        logger.info("Результаты процесса {} отклонены. Причина: {}",
                processId, rejection.getReason());

        return true;
    }

    public UtilizerCapacity getUtilizerCapacity(String utilizerName) {
        UtilizerState utilizer = utilizers.get(utilizerName);
        if (utilizer == null) {
            throw new RuntimeException("Утилизатор не найден: " + utilizerName);
        }

        UtilizerCapacity capacity = new UtilizerCapacity();
        capacity.setUtilizerName(utilizerName);
        capacity.setTotalCapacity(utilizer.getCapacity());
        capacity.setCurrentLoad(utilizer.getCurrentLoad());
        capacity.setAvailableSlots(utilizer.getAvailableSlots());
        capacity.setStatusColor(utilizer.getStatusColor());

        return capacity;
    }

    private void updateUtilizerStatus(UtilizerState utilizer) {
        int load = utilizer.getCurrentLoad();
        int capacity = utilizer.getCapacity();

        if (load == 0) {
            utilizer.setStatus("available");
        } else if (load < capacity) {
            utilizer.setStatus("busy");
        } else {
            utilizer.setStatus("full");
        }

        utilizer.setLastStateChange(LocalDateTime.now());
    }

    public List<ProcessRecord> getProcessHistory(String utilizerName) {
        return processDatabase.getOrDefault(utilizerName, new ArrayList<>());
    }

    public int getActiveProcessesCount() {
        return activeProcesses.size();
    }

    public Map<String, UtilizerState> getAllUtilizers() {
        return new HashMap<>(utilizers);
    }

    public void shutdown() {
        logger.info("Завершение работы сервиса утилизации...");
        processExecutor.shutdown();
        scheduler.shutdown();
        try {
            if (!processExecutor.awaitTermination(60, TimeUnit.SECONDS)) {
                processExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            processExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}