package com.project.app.ServiceImpl;


import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.project.app.Dtos.AdminDto;
import com.project.app.Entity.Admin;
import com.project.app.Entity.Otp;
import com.project.app.Exception.ResourceNotFoundException;
import com.project.app.Repository.AdminRepo;
import com.project.app.Repository.OtpRepo;
import com.project.app.Service.AdminService;
import com.project.app.utils.AppConstants;

@Service 
public class AdminServiceImpl    implements  AdminService{
	
	@Autowired
	private AdminRepo  adminRepo;
	
     @Autowired
     private ModelMapper mapper;
     
     @Autowired
     private OtpRepo  otpRepo;

	@Override
	public AdminDto registerAdmin(AdminDto adminDto) {
		    
		if (adminRepo.existsByEmail(adminDto.getEmail())) {
	        throw new ResourceNotFoundException("duplicate email");
	    }
			Admin admin = mapper.map(adminDto, Admin.class);
			adminRepo.save(admin);
			AdminDto newAdminDto = mapper.map(admin, AdminDto.class);
			return newAdminDto;
		}

	@Override
	public String  generateOtp(String email) {
		
		Optional<Admin>  admin= adminRepo.findByEmail(email);
		
		if (admin.isPresent())
		{
			Otp otp= otpRepo.findByEmail(email);
			if (otp== null) { 
				Random random = new Random();
				int newOtpValue = 100000 + random.nextInt(900000);
                String newOtp = String.valueOf(newOtpValue);

                Otp otpbean = new Otp();
                otpbean.setEmail(email);
                otpbean.setOtp(newOtp);
                otpbean.setVerificationTime(LocalDateTime.now().withSecond(59));
                otpRepo.save(otpbean);

                return otpbean.getOtp();
            } else {
                // Update existing OTP
                Random random = new Random();
                int newOtpValue = 100000 + random.nextInt(900000);
                String newOtp = String.valueOf(newOtpValue);

                otp.setOtp(newOtp);
                otp.setVerificationTime(LocalDateTime.now().withSecond(59));
                otpRepo.save(otp);

                return otp.getOtp();
            }
        } else {
            throw new ResourceNotFoundException("Admin not found");
        }
    }

	@Override
	public Map<String, Object> loginAdmin(String email, String password)  {
		
		{
			Optional<Admin> admin = adminRepo.findByEmailAndPassword(email, password);
			if (admin.isPresent()) {
				String otp = generateOtp(email);
				Map<String,Object> map = new HashMap<>();
				map.put("newEmail", email);
				map.put("otp", otp);
				return map;
				
			} else {
				throw new ResourceNotFoundException(AppConstants.AdminNotFound);
			}
		}
	}
	@Override
	public Boolean verifyOtp(String newOtp,String email) {
		 try {
		        Otp otp = otpRepo.findByOtpAndEmail(newOtp, email);
		        if (otp != null) {
		            return true;
		        } else {
		            
		            System.out.println("OTP verification failed for email: " + email);
		            return false;
		        }
		    } catch (Exception ex) {
		        
		        ex.printStackTrace();


		        return false;
		    }
		 
	}
}
	