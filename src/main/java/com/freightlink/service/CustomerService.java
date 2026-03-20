package com.freightlink.service;

import com.freightlink.dto.customer.AuthResponseDto;
import com.freightlink.dto.customer.CustomerDto;
import com.freightlink.dto.customer.CustomerLoginDto;
import com.freightlink.dto.customer.LoginResponse;
import com.freightlink.entity.Customer;

import java.util.List;

public interface CustomerService {

    public AuthResponseDto addCustomer(CustomerDto cust);

    public AuthResponseDto findCustomer(String id);

    public void updateCustomer(String id, CustomerDto cust);

    public void deleteByCustomerId(String id);

//    public AuthResponseDto loginValidation(CustomerLoginDto customer);

    public List<AuthResponseDto> findAdmins();

    public Customer getByEmail(String email);
}
