package com.aravind.model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class Controller {
	@GetMapping(value = "/demo", produces = { "application/xml", "application/json" })
	public Demo getDemo() {
		Demo b = new Demo();
		b.setId(1);
		b.setName("spring-boot");
		b.setMsg("rod-johnson");
		return b;
	}

	@PostMapping(value = "/savedemo", consumes = { "application/xml", "application/json" }, produces = {
			"application/xml", "application/json" })
	public Demo saveDemo(@RequestBody Demo b) {
		Demo b1 = new Demo();
		b1.setId(b.getId());
		b1.setName(b.getName());
		b1.setMsg(b.getMsg());
		return b1;
	}
}
