package com.example.utilizeremulator.model;


public enum ProcessType {
    PROCESS_1("Измельчение + сжигание"),
    PROCESS_2("Ингибитор + снижение концентрации"),
    PROCESS_3("Химические утилизаторы + исследования");

    private final String description;

    ProcessType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public static ProcessType fromServiceCode(String code) {
        // Маппинг кодов услуг на типы процессов (на основе задания)
        switch(code) {
            case "619": // Утилизация батареек
            case "311": // Утилизация аккумуляторов
            case "543": // Утилизация промышленных отходов
            case "229": // Выезд курьера
            case "415": // Хранение отходов
                return PROCESS_1;

            case "258": // Утилизация лекарственных препаратов
            case "176": // Утилизация химических препаратов
            case "501": // Утилизация медицинских отходов
            case "323": // Эко-паспорт
            case "855": // Формирование карточки предприятия
            case "346": // Формирование карточки частного лица
                return PROCESS_2;

            case "548": // Утилизация ртутных градусников
            case "557": // Утилизация отходов химической промышленности
            case "836": // Независимая экспертиза
            case "659": // Исследования воздушной среды
            case "797": // Исследования твердых отходов
            case "287": // Исследования жидких отходов
                return PROCESS_3;

            default:
                return PROCESS_1;
        }
    }
}