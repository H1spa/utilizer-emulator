package com.example.utilizeremulator;

import com.example.utilizeremulator.controller.UtilizerController;
import com.example.utilizeremulator.servises.StateRecoveryService;
import com.example.utilizeremulator.servises.UtilizeService;
import spark.Spark;

public class UtilizerApp {

    public static void main(String[] args) {
        // Установка порта
        int port = 5000;
        if (args.length > 0) {
            try {
                port = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Неверный порт, используется порт по умолчанию: 5000");
            }
        }

        Spark.port(port);

        System.out.println("==========================================");
        System.out.println("🚀 Запуск эмулятора утилизатора...");
        System.out.println("📡 Порт: " + port);
        System.out.println("==========================================");

        try {
            // Восстановление состояния из БД
            StateRecoveryService.recoverState();

            // Настройка контроллера
            UtilizerController controller = new UtilizerController();
            controller.setupRoutes();

            // Логирование доступных эндпоинтов
            System.out.println("✅ Эмулятор успешно запущен!");
            System.out.println("📌 Доступные эндпоинты:");
            System.out.println("   GET  http://localhost:" + port + "/api/health");
            System.out.println("   GET  http://localhost:" + port + "/api/utilizer/:name/capacity");
            System.out.println("   POST http://localhost:" + port + "/api/utilizer/:name/start");
            System.out.println("   GET  http://localhost:" + port + "/api/utilizer/:name/status/:id");
            System.out.println("   GET  http://localhost:" + port + "/api/utilizer/:name/results/:id");
            System.out.println("==========================================");

            // Добавление shutdown hook для корректного завершения
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                System.out.println("Завершение работы эмулятора...");
                StateRecoveryService.saveState();
                Spark.stop();
            }));

        } catch (Exception e) {
            System.err.println("Ошибка при запуске эмулятора: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}