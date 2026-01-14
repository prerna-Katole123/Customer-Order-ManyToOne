package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.CustomerDto;
import com.example.demo.Entity.Customer;
import com.example.demo.Service.CustomerService;

@RestController
public class CustomerController {
	@Autowired
	CustomerService customerService;

	@PostMapping("customer")
	public ResponseEntity<String> saveCustomer(@RequestBody CustomerDto customerDto) {
		customerService.saveCustomer(customerDto);
		return new ResponseEntity<String>("customer saved", HttpStatus.CREATED);

	}

	@GetMapping("getcustomer/{id}")
	public ResponseEntity<Customer> getCustomer(@PathVariable int id) {
		Customer customer = customerService.getCustomer(id);
		return new ResponseEntity<Customer>(customer, HttpStatus.OK);
	}

	@GetMapping("customers")
	public ResponseEntity<List<Customer>> getAllCustomers() {
		List<Customer> list = customerService.getAllCustomers();
		return new ResponseEntity<List<Customer>>(list, HttpStatus.OK);
	}

	@DeleteMapping("deletecustomer/{id}")
	public ResponseEntity<Void> deleteCustomer(@PathVariable int id) {
		customerService.deleteCustomer(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}

}
