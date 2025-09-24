package com.portero.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class AppConfig {
	
	@Bean("apiResponseBean")
	public com.portero.security.helpers.ApiResponse apiResponse() {
		return new com.portero.security.helpers.ApiResponse();
	}

}
