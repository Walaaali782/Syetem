package com.example.demo.DTO;

public class WarehouseSummaryDTO {
    private Long warehouseId;
    private String name;
    private String workingHours;
    private String location;

    
    
    
    public WarehouseSummaryDTO() {
    }

    public WarehouseSummaryDTO(Long warehouseId, String name) {
        this.warehouseId = warehouseId;
        this.name = name;
    }
    
    
    
    public WarehouseSummaryDTO(Long id, String name, String workingHours, String location) {
        this.warehouseId = id;
        this.name = name;
        this.workingHours = workingHours;
        this.location = location;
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

    
    
    
}