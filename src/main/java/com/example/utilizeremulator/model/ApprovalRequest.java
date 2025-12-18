package com.example.utilizeremulator.model;



public class ApprovalRequest {
    private String approverName;
    private String notes;

    public ApprovalRequest() {}

    public ApprovalRequest(String approverName, String notes) {
        this.approverName = approverName;
        this.notes = notes;
    }

    // Геттеры и сеттеры
    public String getApproverName() { return approverName; }
    public void setApproverName(String approverName) { this.approverName = approverName; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
