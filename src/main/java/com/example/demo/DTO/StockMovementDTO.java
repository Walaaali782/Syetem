package com.example.demo.DTO;

import java.time.LocalDateTime;

public class StockMovementDTO {
    private Long movementId;
    private String movementType;
    private int quantity;
    private LocalDateTime timestamp;
    private Long warehouseId;
    private Long productId;

    public StockMovementDTO() {
    }

    public StockMovementDTO(Long movementId, String movementType, int quantity, LocalDateTime timestamp, Long warehouseId, Long productId) {
        this.movementId = movementId;
        this.movementType = movementType;
        this.quantity = quantity;
        this.timestamp = timestamp;
        this.warehouseId = warehouseId;
        this.productId = productId;
    }

    public Long getMovementId() {
        return movementId;
    }

    public void setMovementId(Long movementId) {
        this.movementId = movementId;
    }

    public String getMovementType() {
        return movementType;
    }

    public void setMovementType(String movementType) {
        this.movementType = movementType;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Long getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(Long warehouseId) {
        this.warehouseId = warehouseId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }
}

