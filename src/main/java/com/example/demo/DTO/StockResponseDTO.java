package com.example.demo.DTO;

public class StockResponseDTO {
    private Long stockId;
    private ProductSummaryDTO product;
    private WarehouseSummaryDTO warehouse;
    private int quantity;
	public Long getStockId() {
		return stockId;
	}
	public void setStockId(Long stockId) {
		this.stockId = stockId;
	}
	public ProductSummaryDTO getProduct() {
		return product;
	}
	public void setProduct(ProductSummaryDTO product) {
		this.product = product;
	}
	public WarehouseSummaryDTO getWarehouse() {
		return warehouse;
	}
	public void setWarehouse(WarehouseSummaryDTO warehouse) {
		this.warehouse = warehouse;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

  
    
    
}