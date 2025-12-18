package com.example.utilizeremulator.servises;

import com.example.utilizeremulator.model.ProcessRequest;
import com.example.utilizeremulator.model.ProcessResult;
import java.util.Random;

public class ProcessSimulator {
    private static final Random random = new Random();

    public ProcessResult simulateProcess(ProcessRequest request) {
        try {
            // Имитация времени выполнения (25-35 секунд)
            int durationSeconds = 25 + random.nextInt(11);

            // Постепенное выполнение процесса
            for (int i = 0; i <= 100; i += 10) {
                Thread.sleep(durationSeconds * 100); // Ускорено для тестирования

                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedException("Процесс прерван");
                }
            }

            // Генерация результатов
            return generateResults(request);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Процесс прерван", e);
        }
    }

    private ProcessResult generateResults(ProcessRequest request) {
        ProcessResult result = new ProcessResult();
        result.setProcessId(request.getId());
        result.setServiceCode(request.getServiceCode());
        result.setServiceName(request.getServiceName());
        result.setUtilizerName(request.getUtilizerName());
        result.setResearcherName(request.getResearcherName());

        // Используем строку вместо enum
        String processTypeStr = request.getProcessType();
        result.setProcessType(processTypeStr);

        result.setCompletionTime(System.currentTimeMillis());

        // Генерация реалистичных данных в зависимости от типа процесса
        if ("PROCESS_1".equals(processTypeStr)) { // Измельчение + сжигание
            result.setDensity(round(0.8 + random.nextDouble() * 1.2, 2)); // 0.8-2.0%
            result.setDispersion(round(90 + random.nextDouble() * 9, 2)); // 90-99%
            result.setMercuryConcentration(round(0.001 + random.nextDouble() * 0.009, 4));
            result.setCreosolConcentration(round(0.005 + random.nextDouble() * 0.015, 4));
            result.setPotassiumHydroxideConcentration(round(0.1 + random.nextDouble() * 0.4, 2));
            result.setHeavyMetalsConcentration(round(0.01 + random.nextDouble() * 0.09, 4));
        } else if ("PROCESS_2".equals(processTypeStr)) { // Ингибитор + снижение концентрации
            result.setDensity(round(1.0 + random.nextDouble() * 0.8, 2)); // 1.0-1.8%
            result.setDispersion(round(85 + random.nextDouble() * 14, 2)); // 85-99%
            result.setMercuryConcentration(round(0.002 + random.nextDouble() * 0.008, 4));
            result.setCreosolConcentration(round(0.003 + random.nextDouble() * 0.007, 4));
            result.setPotassiumHydroxideConcentration(round(0.2 + random.nextDouble() * 0.3, 2));
            result.setHeavyMetalsConcentration(round(0.02 + random.nextDouble() * 0.08, 4));
        } else if ("PROCESS_3".equals(processTypeStr)) { // Химические утилизаторы + исследования
            result.setDensity(round(0.5 + random.nextDouble() * 1.5, 2)); // 0.5-2.0%
            result.setDispersion(round(88 + random.nextDouble() * 11, 2)); // 88-99%
            result.setMercuryConcentration(round(0.0005 + random.nextDouble() * 0.0095, 4));
            result.setCreosolConcentration(round(0.004 + random.nextDouble() * 0.006, 4));
            result.setPotassiumHydroxideConcentration(round(0.15 + random.nextDouble() * 0.35, 2));
            result.setHeavyMetalsConcentration(round(0.015 + random.nextDouble() * 0.085, 4));
        } else { // По умолчанию
            result.setDensity(round(1.0, 2));
            result.setDispersion(round(95.0, 2));
            result.setMercuryConcentration(round(0.005, 4));
            result.setCreosolConcentration(round(0.01, 4));
            result.setPotassiumHydroxideConcentration(round(0.3, 2));
            result.setHeavyMetalsConcentration(round(0.05, 4));
        }

        // Проверка на аномалии (5% шанс)
        if (random.nextInt(100) < 5) {
            createAnomaly(result);
            result.setNeedsReview(true);
            result.setHasDeviationWarning(true);
        } else {
            result.setWithinNormalRange(true);
        }

        return result;
    }

    private void createAnomaly(ProcessResult result) {
        int anomalyField = random.nextInt(6);
        double multiplier = 5 + random.nextDouble() * 5; // Умножение в 5-10 раз

        switch (anomalyField) {
            case 0:
                result.setDensity(result.getDensity() * multiplier);
                result.setAnomalyDescription("Аномальная плотность: " + round(result.getDensity(), 2) + "%");
                break;
            case 1:
                result.setMercuryConcentration(result.getMercuryConcentration() * multiplier);
                result.setAnomalyDescription("Аномальная концентрация ртути: " +
                        round(result.getMercuryConcentration(), 4) + "%");
                break;
            case 2:
                result.setCreosolConcentration(result.getCreosolConcentration() * multiplier);
                result.setAnomalyDescription("Аномальная концентрация креозола: " +
                        round(result.getCreosolConcentration(), 4) + "%");
                break;
            case 3:
                result.setHeavyMetalsConcentration(result.getHeavyMetalsConcentration() * multiplier);
                result.setAnomalyDescription("Аномальная концентрация тяжелых металлов: " +
                        round(result.getHeavyMetalsConcentration(), 4) + "%");
                break;
            case 4:
                result.setDispersion(result.getDispersion() * 0.5); // Уменьшение дисперсности
                result.setAnomalyDescription("Низкая дисперсность: " + round(result.getDispersion(), 2) + "%");
                break;
            case 5:
                result.setPotassiumHydroxideConcentration(result.getPotassiumHydroxideConcentration() * multiplier);
                result.setAnomalyDescription("Аномальная концентрация едкого калия: " +
                        round(result.getPotassiumHydroxideConcentration(), 2) + "%");
                break;
        }
    }

    private double round(double value, int places) {
        if (places < 0) throw new IllegalArgumentException();

        long factor = (long) Math.pow(10, places);
        value = value * factor;
        long tmp = Math.round(value);
        return (double) tmp / factor;
    }
}