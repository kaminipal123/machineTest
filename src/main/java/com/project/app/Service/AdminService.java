package com.project.app.Service;

import java.util.Map;

import com.project.app.Dtos.AdminDto;

public interface AdminService {
	
	AdminDto registerAdmin(AdminDto adminDto);
	
	public String  generateOtp(String email);
	
	Map<String,Object> loginAdmin(String email,String password);
	
	
	public Boolean verifyOtp(String newOtp,String email);

}
