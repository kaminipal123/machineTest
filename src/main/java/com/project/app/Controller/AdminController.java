package com.project.app.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.app.Dtos.AdminDto;
import com.project.app.Service.AdminService;

@RestController
@RequestMapping("/admin")
@CrossOrigin
public class AdminController {
	
	@Autowired
	private AdminService adminService;
	
	 @PostMapping("/registerAdmin")
	    public ResponseEntity<AdminDto> registerAdmin(@RequestBody AdminDto adminDto) {
		 
	        return new ResponseEntity<AdminDto>(adminService.registerAdmin(adminDto),HttpStatus.CREATED);
	    }
	 
	 @GetMapping("/login/{email}/{password}")
	 public ResponseEntity<Map<String,Object>> loginAdmin(@PathVariable String email,@PathVariable String password)
	 {
		return new ResponseEntity<>(adminService.loginAdmin(email, password),HttpStatus.OK);
	 }
	 
	 @GetMapping("/generateOtp")
		public ResponseEntity<String> generateOtp(@PathVariable String email)
		{
			
			return new ResponseEntity<>(adminService.generateOtp(email),HttpStatus.OK);
		}
		
	 @GetMapping("/verify/{verifyOtp}/{email}")
		public ResponseEntity<Map<String,Object>> verifyOtp(@PathVariable String verifyOtp,@PathVariable String email)
		{
		 
			System.out.println(verifyOtp);
			Map<String,Object> map = new HashMap<>();
			String message = null;
			Boolean msg = adminService.verifyOtp(verifyOtp, email);
			System.err.println(msg);
			if(msg)
			{
				message = "verified";
			    map.put("message", message);
			}
			else {
				message = "not verified";
			map.put("message", message);
			}
			return new ResponseEntity<>(map,HttpStatus.OK);
		}
		

}
