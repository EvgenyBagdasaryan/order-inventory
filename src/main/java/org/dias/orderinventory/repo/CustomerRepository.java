package org.dias.orderinventory.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.dias.orderinventory.domain.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {}
