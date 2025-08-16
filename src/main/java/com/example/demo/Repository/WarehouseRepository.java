package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Warehouse;

public interface WarehouseRepository extends JpaRepository<Warehouse, Long>  {
	List<Warehouse> findByNameContainingIgnoreCase(String name);

}