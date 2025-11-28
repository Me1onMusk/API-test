package com.spring.api.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ApiResponse {

	private List<Weather> weather;
	private Main main;
	private Wind wind;

	@Getter
	@Setter
	public static class Weather {
		private String main;
		private String description;
		private String icon;
	}

	@Getter
	@Setter
	public static class Main {
		private double temp;
		private int humidity;
	}

	@Getter
	@Setter
	public static class Wind {
		private double speed;
	}

}
