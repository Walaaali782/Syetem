package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long>  {
	List<Admin> findByNameContainingIgnoreCase(String name);

}