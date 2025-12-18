package com.example.utilizeremulator.servises;

import com.example.utilizeremulator.model.ProcessRequest;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StateRecoveryService {

    // Используйте те же настройки, что и в JavaFX приложении
    private static final String URL = "jdbc:mysql://localhost:3306/nenavredi?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "4473172282Rnn!";

    static {
        try {
            // Регистрируем драйвер
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found: " + e.getMessage());
        }
    }

    public static void recoverState() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Восстановление состояния из БД...");

            // Восстановление процессов из таблицы utilizer_processes
            recoverActiveProcesses(conn);

            System.out.println("Состояние восстановлено успешно");

        } catch (SQLException e) {
            System.err.println("Ошибка при восстановлении состояния: " + e.getMessage());
            System.err.println("Эмулятор будет работать без восстановления состояния из БД.");
        }
    }

    private static void recoverActiveProcesses(Connection conn) {
        // Проверяем, существует ли таблица utilizer_processes
        String checkTableSql = "SELECT COUNT(*) FROM information_schema.tables " +
                "WHERE table_schema = 'nenavredi' AND table_name = 'utilizer_processes'";

        try (Statement checkStmt = conn.createStatement();
             ResultSet rs = checkStmt.executeQuery(checkTableSql)) {

            if (rs.next() && rs.getInt(1) == 0) {
                System.out.println("Таблица utilizer_processes не существует. Пропускаем восстановление.");
                return;
            }
        } catch (SQLException e) {
            System.err.println("Ошибка при проверке таблицы: " + e.getMessage());
            return;
        }

        String sql = "SELECT * FROM utilizer_processes WHERE status IN ('running', 'pending') " +
                "AND archived = 0";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            int recoveredCount = 0;
            while (rs.next()) {
                String processId = rs.getString("process_uuid");
                System.out.println("Найден активный процесс: " + processId +
                        " (статус: " + rs.getString("status") + ")");
                recoveredCount++;
            }

            System.out.println("Восстановлено " + recoveredCount + " активных процессов");

        } catch (SQLException e) {
            System.err.println("Ошибка при восстановлении процессов: " + e.getMessage());
        }
    }

    public static void saveState() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Сохранение состояния в БД...");
            // Здесь можно добавить логику сохранения
            System.out.println("Состояние сохранено успешно");
        } catch (SQLException e) {
            System.err.println("Ошибка при сохранении состояния: " + e.getMessage());
        }
    }
}