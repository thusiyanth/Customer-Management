package com.example.CustomerManagement;

import com.example.CustomerManagement.mapper.CustomerMapper;
import com.example.CustomerManagement.repository.CustomerRepository;
import com.example.CustomerManagement.service.impl.CustomerServicesImpl;
import lombok.AllArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@AllArgsConstructor
class CustomerManagementApplicationTests {

	private final CustomerRepository customerRepository;
	private final CustomerMapper customerMapper;
	private final CustomerServicesImpl customerServices;

	@Test
	void contextLoads() {
	}
}
