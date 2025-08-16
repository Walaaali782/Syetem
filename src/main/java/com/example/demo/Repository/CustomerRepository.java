package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Customer;


public interface CustomerRepository extends JpaRepository<Customer, Long>  {
	List<Customer> findByNameContainingIgnoreCase(String name);
}