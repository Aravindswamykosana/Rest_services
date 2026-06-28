package com.aravind.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.aravind.Serviceimpl.TicketServiceImpl;
import com.aravind.model.Passenger;
import com.aravind.model.Ticket;

@RestController
public class TicketController {
	@Autowired
	private TicketServiceImpl serviceImpl;
	
	@PostMapping(value="/save",
				produces = "application/json",
				consumes = "application/json"
			)
	public ResponseEntity<Ticket> saveTicket(@RequestBody Passenger passenger){
		Ticket ticket = serviceImpl.saveTicket(passenger);
		return new ResponseEntity<Ticket>(ticket,HttpStatus.CREATED);
	}
	
	@GetMapping(value="/get/{id}",
				produces = "application/json"
			)
	public Ticket getTicket(@PathVariable Integer id) {
		return serviceImpl.getTicket(id);
	}
}
