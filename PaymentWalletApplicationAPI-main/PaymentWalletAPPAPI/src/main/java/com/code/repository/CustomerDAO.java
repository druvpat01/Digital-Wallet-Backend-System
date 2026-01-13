package com.code.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.code.model.Customer;

@Repository
public interface CustomerDAO extends JpaRepository<Customer, Integer>{
	
	// Instead of returning null when no customer exists, Spring Data JPA wraps it safely inside an Optional
	// Optional handles the NOT NULL condition so no explicit code required.
	public Optional<Customer> findByUserName(String userName);
	
	public Optional<Customer>findByMobileNo(String mobileNo);
}
