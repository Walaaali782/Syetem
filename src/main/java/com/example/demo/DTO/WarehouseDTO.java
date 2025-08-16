package com.example.demo.DTO;

import java.util.List;

public class WarehouseDTO {
    private Long warehouseId;
    private String name;
    private String workingHours;
    private String location;
    private List<StockDTO> stocks;
    private List<StockMovementDTO> stockMovements;
    
    public WarehouseDTO() {
    }

    
    
    
    
    public WarehouseDTO(Long warehouseId, String name, String workingHours, String location,
            List<StockDTO> stocks, List<StockMovementDTO> stockMovements) {
this.warehouseId = warehouseId;
this.name = name;
this.workingHours = workingHours;
this.location = location;
this.stocks = stocks;
this.stockMovements = stockMovements;
}

	public Long getWarehouseId() {
		return warehouseId;
	}
	public void setWarehouseId(Long warehouseId) {
		this.warehouseId = warehouseId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getWorkingHours() {
		return workingHours;
	}
	public void setWorkingHours(String workingHours) {
		this.workingHours = workingHours;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public List<StockDTO> getStocks() {
		return stocks;
	}
	public void setStocks(List<StockDTO> stocks) {
		this.stocks = stocks;
	}
	public List<StockMovementDTO> getStockMovements() {
		return stockMovements;
	}
	public void setStockMovements(List<StockMovementDTO> stockMovements) {
		this.stockMovements = stockMovements;
	}
    
    
    
    
}