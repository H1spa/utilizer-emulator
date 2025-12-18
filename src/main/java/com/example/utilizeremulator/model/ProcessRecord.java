package com.example.utilizeremulator.model;

import java.time.LocalDateTime;

public class ProcessRecord {
    private String processId;
    private int orderId;
    private String orderNumber;
    private String serviceCode;
    private String serviceName;
    private String utilizerName;
    private String researcherName;
    private String processType;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    // Результаты измерений
    private double density;
    private double dispersion;
    private double mercuryConcentration;
    private double creosolConcentration;
    private double potassiumHydroxideConcentration;
    private double heavyMetalsConcentration;

    // Статус
    private boolean hasDeviationWarning;
    private String anomalyDescription;
    private boolean approved;
    private LocalDateTime approvalTime;
    private String approverName;
    private String rejectionReason;

    // Геттеры и сеттеры
    public String getProcessId() { return processId; }
    public void setProcessId(String processId) { this.processId = processId; }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }

    public String getServiceCode() { return serviceCode; }
    public void setServiceCode(String serviceCode) { this.serviceCode = serviceCode; }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }

    public String getUtilizerName() { return utilizerName; }
    public void setUtilizerName(String utilizerName) { this.utilizerName = utilizerName; }

    public String getResearcherName() { return researcherName; }
    public void setResearcherName(String researcherName) { this.researcherName = researcherName; }

    public String getProcessType() { return processType; }
    public void setProcessType(String processType) { this.processType = processType; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public double getDensity() { return density; }
    public void setDensity(double density) { this.density = density; }

    public double getDispersion() { return dispersion; }
    public void setDispersion(double dispersion) { this.dispersion = dispersion; }

    public double getMercuryConcentration() { return mercuryConcentration; }
    public void setMercuryConcentration(double mercuryConcentration) {
        this.mercuryConcentration = mercuryConcentration;
    }

    public double getCreosolConcentration() { return creosolConcentration; }
    public void setCreosolConcentration(double creosolConcentration) {
        this.creosolConcentration = creosolConcentration;
    }

    public double getPotassiumHydroxideConcentration() { return potassiumHydroxideConcentration; }
    public void setPotassiumHydroxideConcentration(double potassiumHydroxideConcentration) {
        this.potassiumHydroxideConcentration = potassiumHydroxideConcentration;
    }

    public double getHeavyMetalsConcentration() { return heavyMetalsConcentration; }
    public void setHeavyMetalsConcentration(double heavyMetalsConcentration) {
        this.heavyMetalsConcentration = heavyMetalsConcentration;
    }

    public boolean isHasDeviationWarning() { return hasDeviationWarning; }
    public void setHasDeviationWarning(boolean hasDeviationWarning) {
        this.hasDeviationWarning = hasDeviationWarning;
    }

    public String getAnomalyDescription() { return anomalyDescription; }
    public void setAnomalyDescription(String anomalyDescription) {
        this.anomalyDescription = anomalyDescription;
    }

    public boolean isApproved() { return approved; }
    public void setApproved(boolean approved) { this.approved = approved; }

    public LocalDateTime getApprovalTime() { return approvalTime; }
    public void setApprovalTime(LocalDateTime approvalTime) { this.approvalTime = approvalTime; }

    public String getApproverName() { return approverName; }
    public void setApproverName(String approverName) { this.approverName = approverName; }

    public String getRejectionReason() { return rejectionReason; }
    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }
}