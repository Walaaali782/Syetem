package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Stock;

public interface StockRepository extends JpaRepository<Stock, Long>  {
	List<Stock> findByWarehouseWarehouseId(Long warehouseId);

}