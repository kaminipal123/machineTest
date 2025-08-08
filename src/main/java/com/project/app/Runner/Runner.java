package com.project.app.Runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.project.app.Dtos.AdminDto;
import com.project.app.Service.AdminService;

//@Component
public class Runner  implements CommandLineRunner{

	@Autowired
	private AdminService adminService;

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		
		AdminDto adminDto=  new AdminDto();
		adminDto.setName("kaminipal");
		adminDto.setEmail("kaminipal@123");
		adminDto.setMobile("9876543");
		adminDto.setPassword("123");
		adminDto.setProfileImage("lkjhgfdsa");
		adminService.registerAdmin(adminDto);
		
		
	}

}
