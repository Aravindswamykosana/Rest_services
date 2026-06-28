package com.aravind.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.aravind.model.PhoneBook;
import com.aravind.service.PhoneServiceImpl;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class PhoneBookController {
	@Autowired
	private PhoneServiceImpl impl;
	
	@PostMapping(value = "/savecontact",
				produces = "application/json",
				consumes = "application/json"
			)
	public ResponseEntity<PhoneBook> saveContact(@RequestBody PhoneBook book){
		PhoneBook phone = impl.saveContact(book);
		return new ResponseEntity<PhoneBook>(phone,HttpStatus.CREATED);
	}
	
	@GetMapping(value = "/getcontact/{id}"
				,produces = "application/json"
			)
	public ResponseEntity<PhoneBook> getContact(@PathVariable Integer id){
		PhoneBook data = impl.getContact(id);
		return new ResponseEntity<PhoneBook>(data,HttpStatus.ACCEPTED);
	}
	
	@DeleteMapping("/deletecontact/{id}")
	public ResponseEntity<PhoneBook> deleteContact(@PathVariable Integer id) {
	    PhoneBook data = impl.deleteContact(id);
	    if (data != null) {
	        return ResponseEntity.ok(data); // 200 with deleted data
	    } else {
	        return ResponseEntity.notFound().build();  // 404
	    }
	}
	
	@GetMapping("/getAll")
	public List<PhoneBook> getAll(){
		return impl.getAll();
	}

}
