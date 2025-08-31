package com.example.CustomerManagement.controller;

import com.example.CustomerManagement.common.CommonResponse;
import com.example.CustomerManagement.dto.CustomerDTO;
import com.example.CustomerManagement.service.CustomerServices;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@AllArgsConstructor
@RequestMapping("/api/v1/customers")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class CustomerController {

        //SERVICES INJECTION
        private final CustomerServices customerServices;

        @GetMapping("")
        public ResponseEntity<CommonResponse> getAllCustomer(){
        log.info("CustomerController->getAllCustomer->START.");
        CommonResponse commonResponse = customerServices.getAllCustomer();
        return ResponseEntity.status(commonResponse.getStatus()).body(commonResponse);
        }
        /**
         * Create a new customer
         * @param customerDTO Customer object to be created
         * @return CommonResponse response with status and message
         */
        @PostMapping("")
        public ResponseEntity<CommonResponse> createCustomer(@RequestBody CustomerDTO customerDTO) {
                log.info("CustomerController->createCustomer->START.");
                CommonResponse commonResponse = customerServices.createCustomer(customerDTO);
                return ResponseEntity.status(commonResponse.getStatus()).body(commonResponse);
        }
        /**
         * Update an existing customer
         * @param customerDTO Customer object with updated details
         * @return CommonResponse response with status and message
         */
        @PutMapping("")
        public ResponseEntity<CommonResponse> updateCustomer(@RequestBody CustomerDTO customerDTO) {
                log.info("CustomerController->updateCustomer->START.");
                CommonResponse commonResponse = customerServices.updateCustomer(customerDTO);
                return ResponseEntity.status(commonResponse.getStatus()).body(commonResponse);
        }

        /**
         * Delete an existing customer
         * @param customerId ID of the customer to be deleted
         * @return CommonResponse response with status and message
         */
        @DeleteMapping("/{customerId}")
        public ResponseEntity<CommonResponse> deleteCustomer(@PathVariable Long customerId) {
                log.info("CustomerController->deleteCustomer->START.");
                CommonResponse commonResponse = customerServices.deleteCustomer(customerId);
                return ResponseEntity.status(commonResponse.getStatus()).body(commonResponse);
        }
}
