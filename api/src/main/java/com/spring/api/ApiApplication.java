package com.spring.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class ApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiApplication.class, args);
	}

	// 외부 API 호출을 위한 RestTemplate Bean 등록
	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}
	
}
