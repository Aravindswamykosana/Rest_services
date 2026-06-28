package com.aravind.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.aravind.model.Passenger;
import com.aravind.model.Ticket;
@Service
public class TicketServiceImpl implements TicketService {
	private static final String POST_URL = "http://localhost:8080/save";
	private static final String GET_URL = "http://localhost:8080/get/{id}";

//	@Override
//	public Ticket saveTicket(Passenger passenger) {
//		RestTemplate template =new RestTemplate();
//		ResponseEntity<Ticket> body = template.postForEntity(POST_URL, passenger, Ticket.class);
//		return body.getBody();
//	}
//
//	@Override
//	public Ticket getTicket(Integer id) {
//		RestTemplate template =new RestTemplate();
//		ResponseEntity<Ticket> body = template.getForEntity(GET_URL,Ticket.class,id);
//		return body.getBody();
//	}
	
	@Override
	public Ticket saveTicket(Passenger passenger) {
		WebClient web = WebClient.create();
		Ticket ticket = web.post()
						.uri(POST_URL)
						.bodyValue(passenger)
						.retrieve()
						.bodyToMono(Ticket.class)
						.block();//sync call
		return ticket;
	}
	
	@Override
	public Ticket getTicket(Integer id) {
		WebClient web = WebClient.create();
		Ticket ticket = web.get()
				.uri(GET_URL,id).retrieve().bodyToMono(Ticket.class).block();//sync call
				return ticket;
	}

}
