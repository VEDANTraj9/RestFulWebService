package com.web_service.spring.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.web_service.spring.model.Admin;
import com.web_service.spring.service.AdminService;

@RestController
public class AdminController {

	@Autowired
	private AdminService adminService;
		
    Map<Integer, Admin> map = new HashMap<>();

//    @GetMapping
//    public Admin admin() {
//        return new Admin(1, "Vedant Singh", "Vk111");
//    }
    
    @GetMapping("/{id}")
    public Admin getAdminById(@PathVariable int id) {
    	System.out.println("AdminController.getAdminById()");
        return map.get(id); 
    }
    
    @GetMapping("/getAdmins")
    public Map<Integer, Admin>  getAllAdmins() {
    	System.out.println("AdminController.getAllAdmins()");
        return  map; 
    }


    @PostMapping
    public Admin requestBodyInfo(@RequestBody Admin admin) {
        System.out.println("Hello : "+admin);
//        admin.setId(0);
        adminService.saveAdmin(admin);
//    	map.put(admin.getId(), admin);
        return admin;
    }
    
    @PatchMapping
    public Admin updateAdmin(@RequestBody Admin admin) {
    	System.out.println("AdminController.updateAdmin()"); 
    	map.put(admin.getId(), admin);
    	return admin;
    }
    
    @DeleteMapping("/{id}")
    public Admin delAdminById(@PathVariable int id) {
    	System.out.println("AdminController.delAdminById()");
    	return map.remove(id);
    }
}
