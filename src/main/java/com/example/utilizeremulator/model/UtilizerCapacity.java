package com.example.utilizeremulator.model;



public class UtilizerCapacity {
    private String utilizerName;
    private int totalCapacity;
    private int currentLoad;
    private int availableSlots;
    private String statusColor;

    public UtilizerCapacity() {}

    public UtilizerCapacity(String utilizerName, int totalCapacity, int currentLoad) {
        this.utilizerName = utilizerName;
        this.totalCapacity = totalCapacity;
        this.currentLoad = currentLoad;
        this.availableSlots = totalCapacity - currentLoad;
    }

    // Геттеры и сеттеры
    public String getUtilizerName() { return utilizerName; }
    public void setUtilizerName(String utilizerName) { this.utilizerName = utilizerName; }

    public int getTotalCapacity() { return totalCapacity; }
    public void setTotalCapacity(int totalCapacity) { this.totalCapacity = totalCapacity; }

    public int getCurrentLoad() { return currentLoad; }
    public void setCurrentLoad(int currentLoad) { this.currentLoad = currentLoad; }

    public int getAvailableSlots() { return availableSlots; }
    public void setAvailableSlots(int availableSlots) { this.availableSlots = availableSlots; }

    public String getStatusColor() { return statusColor; }
    public void setStatusColor(String statusColor) { this.statusColor = statusColor; }
}