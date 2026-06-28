package com.aravind.service;


import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.http.MediaType;
import com.aravind.model.PhoneBook;
@Service
public class PhoneServiceImpl implements PhoneService{
	
	private static final String POST_URL="http://localhost:8080/savecontact";
	private static final String GET_URL="http://localhost:8080/getcontact/{id}";
	private static final String DELETE_URL="http://localhost:8080/deletecontact/{id}";
	
	@Override
	public PhoneBook saveContact(PhoneBook book) {
		WebClient webClient=WebClient.create();
		PhoneBook data = webClient.post()
				 .uri(POST_URL)
				 .contentType(MediaType.APPLICATION_JSON)
				 .bodyValue(book)
				 .retrieve()
				 .bodyToMono(PhoneBook.class)
				 .block();
		
		return data;
	}

	@Override
	public PhoneBook getContact(Integer id) {
		WebClient webClient=WebClient.create();
		PhoneBook data = webClient.get()
						.uri(GET_URL,id)
						.accept(MediaType.APPLICATION_JSON)
						.retrieve()
						.bodyToMono(PhoneBook.class)
						.block();
		return data;
	}

	@Override
	public boolean deleteContact(Integer id) {
	    WebClient webClient = WebClient.create();
	    try {
	        webClient.delete()
	            .uri(DELETE_URL, id) 
	            .retrieve()
	            .toBodilessEntity()  // Don't expect a body
	            .block();
	        return true;
	    } catch (Exception e) {
	    	System.out.println("exception:::"+e.getMessage());
	        return false;
	    }
	}


}
