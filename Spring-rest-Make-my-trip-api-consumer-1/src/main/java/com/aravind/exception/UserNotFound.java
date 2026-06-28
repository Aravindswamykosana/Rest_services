package com.aravind.exception;


public class UserNotFound extends RuntimeException{

	public UserNotFound(String msg) {
		super(msg);
	}
	public UserNotFound() {
		
	}
	
}
