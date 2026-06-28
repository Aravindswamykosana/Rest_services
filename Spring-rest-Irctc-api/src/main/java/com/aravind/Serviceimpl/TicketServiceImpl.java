package com.aravind.Serviceimpl;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.aravind.model.Passenger;
import com.aravind.model.Ticket;
import com.aravind.service.TicketService;
@Service
public class TicketServiceImpl implements TicketService{

	Map<Integer,Ticket> datamap=new HashMap<>();
	Integer ticketNum=1;
	@Override
	public Ticket saveTicket(Passenger passenger) {
		Ticket ticket=new Ticket();
		BeanUtils.copyProperties(passenger, ticket);
		ticket.setTicketCost(498.59);
		ticket.setTicketStatus("confirmed..!");
		ticket.setTicketNum(ticketNum);
		datamap.put(ticketNum, ticket);
		ticketNum++;
		return ticket;
	}

	@Override
	public Ticket getTicket(Integer id) {
		if(datamap.containsKey(id)) {
			return datamap.get(id);
		}
		return null;
	}

}
