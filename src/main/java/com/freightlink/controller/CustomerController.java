package com.freightlink.controller;

import com.freightlink.dto.customer.AuthResponseDto;
import com.freightlink.dto.customer.CustomerDto;
import com.freightlink.dto.customer.CustomerLoginDto;
import com.freightlink.dto.customer.LoginResponse;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface CustomerController {

    public ResponseEntity<LoginResponse> addCustomer(CustomerDto cust);

    public ResponseEntity<AuthResponseDto> findCustomer(String id);

    public ResponseEntity<Void> updateCustomer(String id, CustomerDto custdto);

    public ResponseEntity<Void> deleteByCustomerId(String id);

    public ResponseEntity<LoginResponse> loginValidation(CustomerLoginDto customer);

    public ResponseEntity<List<AuthResponseDto>> findAdmins();
}
