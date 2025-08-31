package com.example.CustomerManagement.mapper;

import com.example.CustomerManagement.dto.CustomerDTO;
import com.example.CustomerManagement.model.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public static CustomerDTO toCustomerDTO(Customer customer) {
        if (customer == null) {
            return null;
        }
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setId(customer.getIdCustomer());
        customerDTO.setCustomerName(customer.getCustomerName());
        customerDTO.setAddress1(customer.getAddress1());
        customerDTO.setAddress2(customer.getAddress2());
        customerDTO.setCityId(customer.getCityId());
        customerDTO.setEmail(customer.getEmail());
        customerDTO.setPhone(customer.getPhone());
        customerDTO.setMobile(customer.getMobile());
        customerDTO.setIdentificationNo(customer.getIdentificationNo());
        customerDTO.setIsLegal(customer.getIsLegal());
        customerDTO.setIsExistingCus(customer.getIsExistingCus());
        return customerDTO;
    }

    public static Customer toCustomer(CustomerDTO customerDTO) {
        if (customerDTO == null) {
            return null;
        }
        Customer customer = new Customer();
        customer.setIdCustomer(customerDTO.getId());
        customer.setCustomerName(customerDTO.getCustomerName());
        customer.setAddress1(customerDTO.getAddress1());
        customer.setAddress2(customerDTO.getAddress2());
        customer.setCityId(customerDTO.getCityId());
        customer.setEmail(customerDTO.getEmail());
        customer.setPhone(customerDTO.getPhone());
        customer.setMobile(customerDTO.getMobile());
        customer.setIdentificationNo(customerDTO.getIdentificationNo());
        customer.setIsLegal(customerDTO.getIsLegal());
        customer.setIsExistingCus(customerDTO.getIsExistingCus());
        return customer;
    }
}