package com.preetham.RestAPI.service;

import com.preetham.RestAPI.model.Passenger;

public interface ITicketService {
	
	Passenger registerPassenger(Passenger passenger);
	Passenger fetchPassenger(int id);

}
