package com.spring.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.api.dto.ApiResponse;
import com.spring.api.service.ApiService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class ApiController {

	private final ApiService weatherService;

	// 테스트 엔드포인트
	@GetMapping("/api/weather/seoul")
	public ApiResponse getSeoulWeather() {
		return weatherService.getSeoulWeather();
	}

}
