package com.aravind.model;

import lombok.Data;

@Data
public class Passenger {
	private String name;
	private int age;
	private String from;
	private String to;
	private Integer trainNum;
}
