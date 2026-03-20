package com.freightlink.controller;

import com.freightlink.dto.customer.AuthResponseDto;
import com.freightlink.dto.customer.CustomerDto;
import com.freightlink.dto.customer.CustomerLoginDto;
import com.freightlink.dto.customer.LoginResponse;
import com.freightlink.entity.Customer;
import com.freightlink.security.JwtService;
import com.freightlink.service.CustomerService;
import jakarta.security.auth.message.config.AuthConfig;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CustomerControllerImpl implements CustomerController {

    private final CustomerService customerService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public CustomerControllerImpl(CustomerService customerService, AuthenticationManager authenticationManager, JwtService jwtService, PasswordEncoder passwordEncoder) {
        this.customerService = customerService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    @PostMapping("/customer")
    public ResponseEntity<LoginResponse> addCustomer(@Valid @RequestBody CustomerDto cust) {

        String rawPassword = cust.getPassword();

        cust.setPassword(passwordEncoder.encode(cust.getPassword()));

        AuthResponseDto dto = customerService.addCustomer(cust);

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(cust.getEmail(),rawPassword));

        String token = jwtService.generateToken(cust.getEmail());

        return ResponseEntity.status(HttpStatus.CREATED).body(new LoginResponse(dto.getCustomerId(),token,dto.getRole()));
//        return "Stored Customer into Database Successfully";
    }


    @Override
    @GetMapping("/customer/{id}")
    public ResponseEntity<AuthResponseDto> findCustomer(@PathVariable String id) {
        return ResponseEntity.ok(customerService.findCustomer(id));
    }

    @Override
    @PutMapping("/customer/{id}")
    public ResponseEntity<Void> updateCustomer(@PathVariable String id, @Valid @RequestBody CustomerDto custdto) {
       custdto.setPassword(passwordEncoder.encode(custdto.getPassword()));
        customerService.updateCustomer(id, custdto);
        return ResponseEntity.ok().build();
//        return "Updated Customer Successfully";
    }

    @Override
    @DeleteMapping("/customer/{id}")
    public ResponseEntity<Void> deleteByCustomerId(@PathVariable String id) {
        customerService.deleteByCustomerId(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @Override
    @PostMapping("/customer/login")
    public ResponseEntity<LoginResponse> loginValidation(@Valid @RequestBody CustomerLoginDto customer) {

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(customer.getEmail(), customer.getPassword()));

        Customer customer1 = customerService.getByEmail(customer.getEmail());

        String token = jwtService.generateToken(customer1.getEmail());


//        LoginResponse dto = customerService.loginValidation(customer);

        return ResponseEntity.ok(new LoginResponse(customer1.getCustomerId(),token, customer1.getRole().name()));

    }

    @Override
    @GetMapping("/admin")
    public ResponseEntity<List<AuthResponseDto>> findAdmins() {
        List<AuthResponseDto> dto = customerService.findAdmins();

        return ResponseEntity.ok(dto);
    }
}
