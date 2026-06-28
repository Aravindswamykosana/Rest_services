package com.aravind.model;

import lombok.Data;

@Data
public class Ticket {
	private Double ticketCost;
	private String ticketStatus;
	private Integer ticketNum;
	private String name;
	private Integer age;
	private String from;
	private String to;
	private Integer trainNum;
}
