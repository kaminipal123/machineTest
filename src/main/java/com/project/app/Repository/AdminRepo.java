package com.project.app.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.app.Entity.Admin;

public interface AdminRepo  extends  JpaRepository<Admin, Long>{

	Optional<Admin> findByEmailAndPassword(String email, String password);

	boolean existsByEmail(String email);

	Optional<Admin> findByEmail(String email);
	
	

}
