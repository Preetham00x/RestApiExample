package com.preetham.RestAPI.service;

import com.preetham.RestAPI.model.Passenger;
import com.preetham.RestAPI.model.Ticket;

public interface ITicketService {
	
	 int registerPassenger(Passenger passenger);
	Ticket fetchTicket(int id);

}
