package com.project.app.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Modelmapper {
	
	@Bean
	ModelMapper mapper() {
		return new ModelMapper();
		
	}

}
