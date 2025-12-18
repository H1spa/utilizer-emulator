package com.example.utilizeremulator.model;

public class ProcessResult {
    private String processId;
    private String serviceCode;
    private String serviceName;
    private String utilizerName;
    private String researcherName;
    private String processType; // Изменено с ProcessType на String
    private long completionTime;

    // Результаты измерений
    private double density; // плотность в %
    private double dispersion; // дисперсность в %
    private double mercuryConcentration; // концентрация ртути в %
    private double creosolConcentration; // концентрация креозола в %
    private double potassiumHydroxideConcentration; // концентрация едкого калия в %
    private double heavyMetalsConcentration; // концентрация тяжелых металлов в %

    // Флаги и статусы
    private boolean withinNormalRange;
    private boolean needsReview;
    private boolean hasDeviationWarning;
    private String anomalyDescription;

    // Подтверждение результатов
    private boolean approved;
    private long approvalTime;
    private String approverName;
    private String approverNotes;
    private String rejectionReason;

    // Геттеры и сеттеры
    public String getProcessId() { return processId; }
    public void setProcessId(String processId) { this.processId = processId; }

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

    public long getCompletionTime() { return completionTime; }
    public void setCompletionTime(long completionTime) { this.completionTime = completionTime; }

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

    public boolean isWithinNormalRange() { return withinNormalRange; }
    public void setWithinNormalRange(boolean withinNormalRange) { this.withinNormalRange = withinNormalRange; }

    public boolean isNeedsReview() { return needsReview; }
    public void setNeedsReview(boolean needsReview) { this.needsReview = needsReview; }

    public boolean isHasDeviationWarning() { return hasDeviationWarning; }
    public void setHasDeviationWarning(boolean hasDeviationWarning) { this.hasDeviationWarning = hasDeviationWarning; }

    public String getAnomalyDescription() { return anomalyDescription; }
    public void setAnomalyDescription(String anomalyDescription) { this.anomalyDescription = anomalyDescription; }

    public boolean isApproved() { return approved; }
    public void setApproved(boolean approved) { this.approved = approved; }

    public long getApprovalTime() { return approvalTime; }
    public void setApprovalTime(long approvalTime) { this.approvalTime = approvalTime; }

    public String getApproverName() { return approverName; }
    public void setApproverName(String approverName) { this.approverName = approverName; }

    public String getApproverNotes() { return approverNotes; }
    public void setApproverNotes(String approverNotes) { this.approverNotes = approverNotes; }

    public String getRejectionReason() { return rejectionReason; }
    public void setRejectionReason(String rejectionReason) { this.rejectionReason = rejectionReason; }
}