package com.example.CustomerManagement.service;

import com.example.CustomerManagement.common.CommonResponse;
import com.example.CustomerManagement.dto.CustomerDTO;
import com.example.CustomerManagement.model.Customer;

public interface CustomerServices {
    /**
     * Get all customers
     * @return  CommonResponse  customers list
     */
    CommonResponse getAllCustomer();
    /**
     * Create a new customer
     * @param customer Customer object to be created
     * @return CommonResponse response with status and message
     */
    CommonResponse createCustomer(CustomerDTO customer);

    /**
     * Update an existing customer
     * @param customer Customer object with updated details
     * @return CommonResponse response with status and message
     */
    CommonResponse updateCustomer(CustomerDTO customer);

    /**
     * Delete an existing customer
     * @param customerId ID of the customer to be deleted
     * @return CommonResponse response with status and message
     */
    CommonResponse deleteCustomer(Long customerId);
}
