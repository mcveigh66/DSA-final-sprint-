package com.warehouse.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.warehouse.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}