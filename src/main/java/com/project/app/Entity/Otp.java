package com.project.app.Entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.GeneratorType;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Otp {
	
	@Id
	
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private long id;
	
	private String email;
	
	private String otp;
	
	private LocalDateTime verificationTime ;
	

}
