package com.aravind.model;

import java.time.LocalDateTime;

import lombok.Data;
@Data
public class Error {
	String msg;
	String code;
	LocalDateTime date;
}
