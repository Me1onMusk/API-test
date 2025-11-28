package com.spring.api.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;

@Component
@Getter
@Setter
@ConfigurationProperties(prefix = "openweather")
public class ApiProperties {
	
	private String baseUrl;
	private String authKey;
	private double seoulLat;
	private double seoulLon;

}
