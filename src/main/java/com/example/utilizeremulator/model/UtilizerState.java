package com.example.utilizeremulator.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class UtilizerState {
    private String name;
    private String description;
    private int capacity;
    private int currentLoad;
    private String status;
    private String ipAddress;
    private int port;
    private List<ProcessRequest> activeProcesses = new ArrayList<>();
    private LocalDateTime lastStateChange;
    private boolean isEmergencyStop = false;
    private List<String> availableServices;

    // Геттеры и сеттеры
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public int getCurrentLoad() { return currentLoad; }
    public void setCurrentLoad(int currentLoad) { this.currentLoad = currentLoad; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public int getPort() { return port; }
    public void setPort(int port) { this.port = port; }

    public List<ProcessRequest> getActiveProcesses() { return activeProcesses; }
    public void setActiveProcesses(List<ProcessRequest> activeProcesses) {
        this.activeProcesses = activeProcesses;
    }

    public LocalDateTime getLastStateChange() { return lastStateChange; }
    public void setLastStateChange(LocalDateTime lastStateChange) {
        this.lastStateChange = lastStateChange;
    }

    public boolean isEmergencyStop() { return isEmergencyStop; }
    public void setEmergencyStop(boolean emergencyStop) {
        isEmergencyStop = emergencyStop;
    }

    public List<String> getAvailableServices() { return availableServices; }
    public void setAvailableServices(List<String> availableServices) {
        this.availableServices = availableServices;
    }

    // Методы бизнес-логики
    public boolean isAvailable() {
        return currentLoad < capacity && !isEmergencyStop && !"maintenance".equals(status);
    }

    public int getAvailableSlots() {
        return capacity - currentLoad;
    }

    public String getStatusColor() {
        if (isEmergencyStop) return "RED";
        if ("maintenance".equals(status)) return "GRAY";
        if (currentLoad == 0) return "GREEN";
        if (currentLoad < capacity) return "YELLOW";
        return "RED";
    }
}