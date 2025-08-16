package com.example.demo.DTO;

public class StockDTO {
    private Long stockId;
    private ProductSummaryDTO product;
    private int quantity;
    
    
    
    
    
    
    public StockDTO() {
    }

    public StockDTO(Long stockId, ProductSummaryDTO product, int quantity) {
        this.stockId = stockId;
        this.product = product;
        this.quantity = quantity;
    }

    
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
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
    
    
    
}
