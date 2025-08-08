package com.project.app.Repository;

import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;

import com.project.app.Entity.Otp;

public interface OtpRepo extends JpaRepository<Otp, Long> {

	Otp findByOtpAndEmail(String newOtp, String email);

	Otp findByEmail(String email);

	

}
