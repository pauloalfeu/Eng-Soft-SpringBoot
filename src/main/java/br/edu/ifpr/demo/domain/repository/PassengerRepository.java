package br.edu.ifpr.demo.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifpr.demo.domain.Passenger;

public interface PassengerRepository extends  JpaRepository<Passenger, Long> {
    
}
