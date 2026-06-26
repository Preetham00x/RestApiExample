package com.preetham.RestAPI.service;

import com.preetham.RestAPI.model.Passenger;
import com.preetham.RestAPI.model.Ticket;

public interface ITicketService {
	
	Passenger registerPassenger(Passenger passenger);
	Ticket fetchPassenger(int id);

}
