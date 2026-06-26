package com.preetham.RestAPI.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.preetham.RestAPI.model.Passenger;
import com.preetham.RestAPI.model.Ticket;
import com.preetham.RestAPI.service.ITicketService;

public class TicketController {
	@Autowired
	private ITicketService service;
	
	@PostMapping("/get-ticketNumber")
	public ResponseEntity<Integer> generateTicketNumnber(@RequestBody Passenger passenger){
		int ticketnumber=service.registerPassenger(passenger);
		return new ResponseEntity<Integer>(ticketnumber,HttpStatus.CREATED);
		
	}
	
	@GetMapping("/get-ticket/{ticketNumber}")
	public ResponseEntity<Ticket> generateTicket(@PathVariable("ticketNumber") int ticketNumber){
		Ticket ticketno=service.fetchTicket(ticketNumber);
		return new ResponseEntity<Ticket>(ticketno,HttpStatus.OK);
	
	}
}
