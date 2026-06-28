package com.aravind.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.aravind.model.Passenger;
import com.aravind.model.Ticket;
import com.aravind.service.TicketServiceImpl;

@Controller
public class TicketController {
	
	@Autowired
	private TicketServiceImpl impl;
	
	@GetMapping("/saveform")
	public String loadForm(Model model) {
		model.addAttribute("form", new Passenger());
		return "index";
	}
	
	@PostMapping("/saveform")
	public String submitForm(@ModelAttribute("form") Passenger passenger,Model model) {
		Ticket ticket = impl.saveTicket(passenger);
		model.addAttribute("msg", "Your ticket number is::"+ticket.getTicketNum());
		System.out.println("data::"+ticket);
		return "index";
	}
	
	@GetMapping("/ticket")
	public String ticket(Model model) {
		model.addAttribute("ticket", new Ticket());
		return "data";
	}
	@GetMapping("/getticket")
	public String getTicketData(@RequestParam Integer id, Model model) {
	    Ticket ticket = impl.getTicket(id);
	    if (ticket != null) {
	        model.addAttribute("ticket", ticket);
	    } else {
	        model.addAttribute("error", "Ticket not found for ID: " + id);
	    }
	    return "data"; 
	}

	
}
