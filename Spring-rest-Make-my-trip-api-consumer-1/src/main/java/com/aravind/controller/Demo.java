package com.aravind.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aravind.exception.UserNotFound;

@RestController
public class Demo {
	
	@GetMapping("/welcome")
	public String welcome() {
		int i=10/0;
		return "welcome to the dashboard..!";
	}
	
	@GetMapping("/greet")
	public String greet(@RequestParam int id) throws Exception {
		if(id==1) {
			return "hi";
		}
		else if(id==2){
			return "hello";
		}
		else {
			throw new UserNotFound("user not found for fetching..!");
		}
	}
}
