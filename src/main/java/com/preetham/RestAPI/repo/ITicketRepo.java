package com.preetham.RestAPI.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.preetham.RestAPI.model.Passenger;

public interface ITicketRepo extends JpaRepository<Passenger, Integer> {

}
