package com.preetham.RestAPI.service;

import java.util.Optional;

import com.preetham.RestAPI.model.Passenger;
import com.preetham.RestAPI.model.Ticket;
import com.preetham.RestAPI.repo.ITicketRepo;

public class TicketService implements ITicketService {

	private ITicketRepo repo;
	@Override
	public Passenger registerPassenger(Passenger passenger) {
		
		Passenger pass= repo.save(passenger);
		int ticket= pass.getPid();
		return ticket;
	}

	@Override
	public Ticket fetchPassenger(int id) {
		 Optional<Passenger> optional = repo.findById(id);
		 return optional.get();
	}
	

}
