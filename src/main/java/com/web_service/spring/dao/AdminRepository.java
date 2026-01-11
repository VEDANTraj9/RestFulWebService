package com.web_service.spring.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.web_service.spring.model.Admin;

public interface AdminRepository extends JpaRepository<Admin, Integer> {

	
}
