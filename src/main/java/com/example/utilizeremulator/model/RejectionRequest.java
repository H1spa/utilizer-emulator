package com.example.utilizeremulator.model;



public class RejectionRequest {
    private String reason;
    private String reviewerName;

    public RejectionRequest() {}

    public RejectionRequest(String reason, String reviewerName) {
        this.reason = reason;
        this.reviewerName = reviewerName;
    }

    // Геттеры и сеттеры
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public String getReviewerName() { return reviewerName; }
    public void setReviewerName(String reviewerName) { this.reviewerName = reviewerName; }
}