package com.freightlink.service;

import com.freightlink.dto.customer.AuthResponseDto;
import com.freightlink.dto.customer.CustomerDto;
import com.freightlink.dto.customer.CustomerLoginDto;
import com.freightlink.dto.customer.LoginResponse;
import com.freightlink.entity.Customer;
import com.freightlink.entity.type.AccountStatus;
import com.freightlink.entity.type.PreferredMode;
import com.freightlink.entity.type.Role;
import com.freightlink.exception.BusinessException;
import com.freightlink.repository.CustomerRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService{

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }


    @Override
    public AuthResponseDto addCustomer(CustomerDto cust) {

        Role role;
        PreferredMode mode;
        AccountStatus status = AccountStatus.ACTIVE;

        if(cust.getRole().equals("ADMIN")){
            role = Role.ADMIN;
        }
        else{
            role = Role.CUSTOMER;
        }


            if(cust.getPreferredMode().equals("ROAD")){
                mode = PreferredMode.ROAD;
            }
            else if(cust.getPreferredMode().equals("RAIL")){
                mode = PreferredMode.RAIL;
            }
            else if(cust.getPreferredMode().equals("NA")){
                mode = PreferredMode.NA;
            }
            else{
                mode = PreferredMode.SEA;
            }


//        if(role == Role.ADMIN){
//            throw new BusinessException("Cannot Create a Admin Login");
//        }


        Customer customer = new Customer(cust.getName(),cust.getEmail(),cust.getMobile(),cust.getPassword(),role,mode,status);



        Customer newCustomer = customerRepository.save(customer);

        AuthResponseDto dto = new AuthResponseDto();
        dto.setCustomerId(newCustomer.getCustomerId());
        dto.setName(newCustomer.getName());
        dto.setEmail(newCustomer.getEmail());
        dto.setMobile(newCustomer.getMobile());
        dto.setPassword(newCustomer.getPassword());

        if(cust.getPreferredMode() != null){
            dto.setPreferredMode(newCustomer.getPreferredMode().name());
        }

        dto.setRole(newCustomer.getRole().name());

        return dto;

    }


    @Override
    public AuthResponseDto findCustomer(String id) {
        Customer cust = customerRepository.findByCustomerId(id);

        return new AuthResponseDto(cust.getCustomerId(), cust.getName(), cust.getEmail(), cust.getMobile(), cust.getPassword(), cust.getPreferredMode().name(), cust.getRole().name());

    }


    @Override
    @Transactional
    public void deleteByCustomerId(String id) {
        Customer cust = customerRepository.findByCustomerId(id);
        cust.setAccountStatus(AccountStatus.INACTIVE);
    }

    @Override
    @Transactional
    public void updateCustomer(String id, CustomerDto cust) {
        Customer customer = customerRepository.findByCustomerId(id);

        customer.setName(cust.getName());
        customer.setEmail(cust.getEmail());
        customer.setMobile(cust.getMobile());
        customer.setPassword(cust.getPassword());

        if(cust.getPreferredMode().equals("ROAD")){
            customer.setPreferredMode(PreferredMode.ROAD);
        }
        else if(cust.getPreferredMode().equals("RAIL")){
            customer.setPreferredMode(PreferredMode.RAIL);
        }
        else{
            customer.setPreferredMode(PreferredMode.SEA);
        }

    }


//    @Override
//    public AuthResponseDto loginValidation(CustomerLoginDto customer) {
//
//            Customer newCustomer = customerRepository.findByEmail(customer.getEmail());
//
//
//
//            if(newCustomer == null){
//                throw new BusinessException("Email is Wrong!");
//            }
//            else{
//                if(!newCustomer.getPassword().equals(customer.getPassword())){
//                    throw new BusinessException("Password is Wrong!");
//                }
//                else if(newCustomer.getAccountStatus() == AccountStatus.INACTIVE){
//                    throw new BusinessException("Account is Deleted!");
//                }
//                else{
//                    AuthResponseDto dto = new AuthResponseDto();
//                    dto.setCustomerId(newCustomer.getCustomerId());
//                    dto.setName(newCustomer.getName());
//                    dto.setEmail(newCustomer.getEmail());
//                    dto.setMobile(newCustomer.getMobile());
//                    dto.setPassword(newCustomer.getPassword());
//                    dto.setPreferredMode(newCustomer.getPreferredMode().name());
//                    dto.setRole(newCustomer.getRole().name());
//
//                    return dto;
//                }
//            }
//
//
//
//    }

    @Override
    public List<AuthResponseDto> findAdmins() {
        List<Customer> admins = customerRepository.findByRole(Role.ADMIN);

        List<AuthResponseDto> dto = new ArrayList<>();

        for(Customer admin: admins){
            AuthResponseDto temp = new AuthResponseDto();
            temp.setCustomerId(admin.getCustomerId());
            temp.setName(admin.getName());
            temp.setEmail(admin.getEmail());
            temp.setMobile(admin.getMobile());
            temp.setPassword(admin.getPassword());
            temp.setPreferredMode(admin.getPreferredMode().name());
            temp.setRole(admin.getRole().name());


            dto.add(temp);
        }

        return dto;
    }


    @Override
    public Customer getByEmail(String email) {
        return customerRepository.findByEmail(email);
    }
}
