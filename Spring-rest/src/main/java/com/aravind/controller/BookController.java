package com.aravind.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.aravind.model.Book1;

@RestController
public class BookController {
	
	@GetMapping(value="/book",
				produces = {"application/xml","application/json"}
			)
	public Book1 getBook() {
		Book1 b=new Book1();
		b.setId(1);
		b.setName("spring-boot");
		b.setAuthor("rod-johnson");
		return b;
	}
	
	@PostMapping(value="/savebook",
				 consumes = {"application/xml","application/json"},
				 produces = {"application/xml","application/json"}
			)
	public Book1 saveBook(@RequestBody Book1 b) {
		Book1 b1=new Book1();
		b1.setId(b.getId());
		b1.setName(b.getName());
		b1.setAuthor(b.getAuthor());
		return b1;
	}
}
