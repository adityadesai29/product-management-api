package com.tka.dto;

public class ProductDeleteResponseDTO {
    private int id;
    private String statusMessage;

    public ProductDeleteResponseDTO(int id, String statusMessage) {
        this.id = id;
        this.statusMessage = statusMessage;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getStatusMessage() { return statusMessage; }
    public void setStatusMessage(String statusMessage) { this.statusMessage = statusMessage; }
}