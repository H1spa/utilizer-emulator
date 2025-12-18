package com.example.utilizeremulator.model;



import java.time.Instant;

public class ProcessStatus {
    private String processId;
    private String status;
    private int progress;
    private String estimatedTimeRemaining;
    private Instant startTime;
    private String currentStep;

    public ProcessStatus() {}

    public ProcessStatus(String processId, String status, int progress) {
        this.processId = processId;
        this.status = status;
        this.progress = progress;
    }

    // Геттеры и сеттеры
    public String getProcessId() { return processId; }
    public void setProcessId(String processId) { this.processId = processId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getProgress() { return progress; }
    public void setProgress(int progress) { this.progress = progress; }

    public String getEstimatedTimeRemaining() { return estimatedTimeRemaining; }
    public void setEstimatedTimeRemaining(String estimatedTimeRemaining) {
        this.estimatedTimeRemaining = estimatedTimeRemaining;
    }

    public Instant getStartTime() { return startTime; }
    public void setStartTime(Instant startTime) { this.startTime = startTime; }

    public String getCurrentStep() { return currentStep; }
    public void setCurrentStep(String currentStep) { this.currentStep = currentStep; }
}
