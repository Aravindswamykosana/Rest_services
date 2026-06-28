package com.aravind.service;

import com.aravind.model.Passenger;
import com.aravind.model.Ticket;

public interface TicketService {
	public Ticket saveTicket(Passenger passenger);
	public Ticket getTicket(Integer id);
}
