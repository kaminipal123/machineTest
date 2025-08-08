package com.project.app.handler;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;


import com.project.app.Dtos.ApiResponse;
import com.project.app.Exception.ResourceNotFoundException;

@RestController
public class GlobalExceptionHandler {
	

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse> resourceNotFoundException(ResourceNotFoundException e)
	{

		ApiResponse response = ApiResponse.builder() 
				.msg(e.getMessage()) 
				.status(HttpStatus.NOT_FOUND) 
				.success(false).build();
		
		return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
	}
	
	
}