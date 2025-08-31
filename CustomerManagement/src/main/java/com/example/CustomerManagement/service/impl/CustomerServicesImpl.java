package com.example.CustomerManagement.service.impl;

import com.example.CustomerManagement.common.CommonResponse;
import com.example.CustomerManagement.dto.CustomerDTO;
import com.example.CustomerManagement.mapper.CustomerMapper;
import com.example.CustomerManagement.model.Customer;
import com.example.CustomerManagement.repository.CustomerRepository;
import com.example.CustomerManagement.service.CustomerServices;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class CustomerServicesImpl implements CustomerServices {

    //REPOSITORY INJECTION
    private  final CustomerRepository customerRepository;

    //MAPPER INJECTION
    private final CustomerMapper customerMapper;

    /**
     * Get all customers
     * @return  CommonResponse  customers list
     */
    @Override
    public CommonResponse getAllCustomer() {
        log.info("CustomerServicesImpl->getAllCustomer->START.");
        List<Customer> customersList= customerRepository.findAll();

        if(customersList.isEmpty()){
            log.error("ERROR : Customer list is empty");
            throw new RuntimeException("ERROR : Customer list is empty");
        }
        log.info("CustomerServicesImpl->getAllCustomer->END.");
        List<CustomerDTO>  customerResponseList= customersList.stream().map(CustomerMapper::toCustomerDTO).toList();

        CommonResponse commonResponse = new CommonResponse();
        commonResponse.setData(customerResponseList);
        commonResponse.setStatus(HttpStatus.OK);
        commonResponse.setMessage("SUCCESS : Customer list retrieved successfully");
        return commonResponse;
    }
    /**
     * Create a new customer
     * @param customer Customer object to be created
     * @return CommonResponse response with status and message
     */
    @Override
    public CommonResponse createCustomer(CustomerDTO customer) {
        log.info("CustomerServicesImpl->createCustomer->START.");
        if(customer.getId()!=null){
            log.error("CustomerServicesImpl->createCustomer->END.");
            throw new RuntimeException("ERROR : Customer ID must be null when creating a new customer");
        }
        Customer customerEntity = CustomerMapper.toCustomer(customer);
        Customer savedCustomer = customerRepository.save(customerEntity);
        CommonResponse commonResponse = new CommonResponse();
        commonResponse.setStatus(HttpStatus.CREATED);
        commonResponse.setMessage("SUCCESS : Customer created successfully");
        commonResponse.setData(savedCustomer);
        log.info("CustomerServicesImpl->createCustomer->END.");
        return commonResponse;
    }
    /**
     * Update an existing customer
     * @param customer Customer object with updated details
     * @return CommonResponse response with status and message
     */
    @Override
    public CommonResponse updateCustomer(CustomerDTO customer) {
        log.info("CustomerServicesImpl->updateCustomer->START.");
        Customer customerEntity = CustomerMapper.toCustomer(customer);
        if (!customerRepository.existsById(customerEntity.getIdCustomer())) {
            log.error("ERROR : Customer not found");
            throw new RuntimeException("ERROR : Customer not found");
        }
        Customer updatedCustomer = customerRepository.save(customerEntity);
        CommonResponse commonResponse = new CommonResponse();
        commonResponse.setStatus(HttpStatus.OK);
        commonResponse.setMessage("SUCCESS : Customer updated successfully");
        commonResponse.setData(updatedCustomer);
        log.info("CustomerServicesImpl->updateCustomer->END.");
        return commonResponse;
    }

    /**
     * Delete an existing customer
     * @param customerId ID of the customer to be deleted
     * @return CommonResponse response with status and message
     */
    @Override
    public CommonResponse deleteCustomer(Long customerId) {
        log.info("CustomerServicesImpl->deleteCustomer->START.");
        if (!customerRepository.existsById(customerId)) {
            log.error("ERROR : Customer not found provided id: {}", customerId);
            throw new RuntimeException("ERROR : Customer not found");
        }
        customerRepository.deleteById(customerId);
        CommonResponse commonResponse = new CommonResponse();
        commonResponse.setStatus(HttpStatus.OK);
        commonResponse.setMessage("SUCCESS : Customer deleted successfully");
        log.info("CustomerServicesImpl->deleteCustomer->END.");
        return commonResponse;
    }
}
