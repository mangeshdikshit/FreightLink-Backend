package com.freightlink.repository;

import com.freightlink.entity.Customer;
import com.freightlink.entity.type.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, String> {

    public Customer findByCustomerId(String id);

//    public String updateCustomerDetails(CustomerDto custdto);
//
    public void deleteByCustomerId(String id);

    public Customer findByEmail(String email);

    public List<Customer> findByRole(Role role);
}
