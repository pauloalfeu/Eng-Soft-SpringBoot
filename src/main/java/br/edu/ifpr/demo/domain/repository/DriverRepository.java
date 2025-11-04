package br.edu.ifpr.demo.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifpr.demo.domain.Driver;

public interface DriverRepository extends JpaRepository<Driver, Long> {

}
