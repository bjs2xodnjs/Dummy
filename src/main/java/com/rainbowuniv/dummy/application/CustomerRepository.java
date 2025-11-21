package com.rainbowuniv.dummy.application;

import com.rainbowuniv.dummy.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, String> {

}
