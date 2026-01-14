package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.CustomerDto;
import com.example.demo.Entity.Customer;
import com.example.demo.Entity.Order;
import com.example.demo.Repo.CustomerRepo;
import com.example.demo.Repo.OrderRepo;

@Service
public class CustomerSerImpl implements CustomerService {

	@Autowired
	CustomerRepo customerRepo;

	@Autowired
	OrderRepo orderRepo;

	@Override
	public void saveCustomer(CustomerDto customerDto) {
		Customer customer = new Customer();
		customer.setAddress(customerDto.getAddress());
		customer.setName(customerDto.getName());

		List<Order> list = customerDto.getOrders();
		for (Order order : list) {
			order.setCustomer(customer);
			orderRepo.save(order);
		}

	}

	@Override
	public Customer getCustomer(int id) {
		return customerRepo.findById(id).get();
	}

	@Override
	public List<Customer> getAllCustomers() {
		return customerRepo.findAll();
	}

	@Override
	public void deleteCustomer(int id) {
		customerRepo.deleteById(id);

	}

}
