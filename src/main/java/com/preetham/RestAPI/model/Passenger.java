package com.preetham.RestAPI.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Passenger {
	@Id
	private int pid;
	
	private String name;
	
	private String departure;
	
	private String arrival;
	
	private String dateOfJouney;

	public Integer getPid() {
		return pid;
	}

	public void setPid(Integer pid) {
		this.pid = pid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDeparture() {
		return departure;
	}

	public void setDeparture(String departure) {
		this.departure = departure;
	}

	public String getArrival() {
		return arrival;
	}

	public void setArrival(String arrival) {
		this.arrival = arrival;
	}

	public String getDateOfJouney() {
		return dateOfJouney;
	}

	public void setDateOfJouney(String dateOfJouney) {
		this.dateOfJouney = dateOfJouney;
	}

	public Passenger(Integer pid, String name, String departure, String arrival, String dateOfJouney) {
		super();
		this.pid = pid;
		this.name = name;
		this.departure = departure;
		this.arrival = arrival;
		this.dateOfJouney = dateOfJouney;
	}

	public Passenger() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Passenger [pid=" + pid + ", name=" + name + ", departure=" + departure + ", arrival=" + arrival
				+ ", dateOfJouney=" + dateOfJouney + "]";
	}

}
