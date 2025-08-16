package com.example.demo.DTO;

import java.math.BigDecimal;

import com.example.demo.Entity.Product;

public class ProductSummaryDTO {
    private Long productId;
    private String name;
    private String code;
    private int stockQuantity;
    private BigDecimal price;

 
    
	public ProductSummaryDTO() {
		
	}
    
	public ProductSummaryDTO(Product product) {
	    this.productId = product.getProductId();
	    this.name = product.getName();
	    this.code = product.getCode();
	    this.stockQuantity = product.getStockQuantity();
	    this.price = product.getPrice();
	}

	public BigDecimal getPrice() {
		return price;
	}
	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}

	public int getStockQuantity() {
		return stockQuantity;
	}
	public void setStockQuantity(int stockQuantity) {
		this.stockQuantity = stockQuantity;
	}

   
}