package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Supplier;


public interface SupplierRepository extends JpaRepository<Supplier, Long> {
	List<Supplier> findByNameContainingIgnoreCase(String name);

}