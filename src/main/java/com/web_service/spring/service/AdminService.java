package com.web_service.spring.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.web_service.spring.dao.AdminRepository;
import com.web_service.spring.model.Admin;

@Service
public class AdminService {

	@Autowired
	private AdminRepository adminRepository;
	
	public Admin saveAdmin(Admin admin) {
		if (admin != null) {
			adminRepository.save(admin);
		}
		return admin;
	}
}
