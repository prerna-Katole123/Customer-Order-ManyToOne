package com.example.demo.Service;

import java.util.List;

import com.example.demo.Dto.CustomerDto;
import com.example.demo.Entity.Customer;

public interface CustomerService {

	public void saveCustomer(CustomerDto customerDto);
	
	public Customer getCustomer(int id);
	
	public List<Customer> getAllCustomers();
	
	public void deleteCustomer(int id);
}
