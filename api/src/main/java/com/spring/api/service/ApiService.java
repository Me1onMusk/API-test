package com.spring.api.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.spring.api.config.ApiProperties;
import com.spring.api.dto.ApiResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApiService {

	private final RestTemplate restTemplate;
	private final ApiProperties apiProperties;

	public ApiResponse getSeoulWeather() {

		String baseUrl = apiProperties.getBaseUrl();

		if (baseUrl == null || !baseUrl.startsWith("http"))
			throw new IllegalStateException("OpenWeather baseUrl 설정이 잘못되었습니다: " + baseUrl);

		String url = UriComponentsBuilder
			.fromUriString(baseUrl)
			.queryParam("lat", apiProperties.getSeoulLat())
			.queryParam("lon", apiProperties.getSeoulLon())
			.queryParam("units", "metric")
			.queryParam("lang", "kr")
			.queryParam("appid", apiProperties.getAuthKey())
			.build()
			.toUriString();

		ApiResponse response = restTemplate.getForObject(url, ApiResponse.class);

		// 콘솔 출력
		if (response != null && response.getMain() != null) {
			System.out.println("==============================");
			System.out.println("   📌 서울 현재 날씨 정보");
			System.out.println("==============================");
			System.out.println("🌡  기온      : " + response.getMain().getTemp());
			System.out.println("💧  습도      : " + response.getMain().getHumidity());
			if (response.getWind() != null)
				System.out.println("💨  풍속      : " + response.getWind().getSpeed());
			if (response.getWeather() != null && !response.getWeather().isEmpty())
				System.out.println("☁️  날씨 설명 : " + response.getWeather().get(0).getDescription());
			System.out.println("==============================\n");
		} else {
			System.out.println("❗ 서울 날씨 정보를 불러올 수 없습니다.");
		}

		return response;
	}

}
