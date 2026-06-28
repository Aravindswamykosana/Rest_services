package com.aravind.model;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ErrorHandler {
	private String msg;
	private String code;
	private LocalDateTime when;
}
