package com.example.utilizeremulator.model;

import java.time.Instant;

public class ProcessRequest {
    private String id;
    private int orderId;
    private String orderNumber;
    private int serviceId;
    private String serviceCode;
    private String serviceName;
    private String utilizerName;
    private String processType; // Изменяем с ProcessType на String
    private Instant startTime;
    private Instant estimatedCompletionTime;
    private int progress;
    private String status;
    private int researcherId;
    private String researcherName;

    public ProcessRequest() {
        this.startTime = Instant.now();
        this.status = "pending";
        this.progress = 0;
    }

    // Геттеры и сеттеры
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }

    public int getServiceId() { return serviceId; }
    public void setServiceId(int serviceId) { this.serviceId = serviceId; }

    public String getServiceCode() { return serviceCode; }
    public void setServiceCode(String serviceCode) { this.serviceCode = serviceCode; }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }

    public String getUtilizerName() { return utilizerName; }
    public void setUtilizerName(String utilizerName) { this.utilizerName = utilizerName; }

    public String getProcessType() { return processType; } // Изменено
    public void setProcessType(String processType) { this.processType = processType; } // Изменено

    public Instant getStartTime() { return startTime; }
    public void setStartTime(Instant startTime) { this.startTime = startTime; }

    public Instant getEstimatedCompletionTime() { return estimatedCompletionTime; }
    public void setEstimatedCompletionTime(Instant estimatedCompletionTime) {
        this.estimatedCompletionTime = estimatedCompletionTime;
    }

    public int getProgress() { return progress; }
    public void setProgress(int progress) { this.progress = progress; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getResearcherId() { return researcherId; }
    public void setResearcherId(int researcherId) { this.researcherId = researcherId; }

    public String getResearcherName() { return researcherName; }
    public void setResearcherName(String researcherName) { this.researcherName = researcherName; }
}