package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Order;
import com.example.demo.Repo.OrderRepo;
@Service
public class OrderSerImpl implements OrderService{

	@Autowired
	OrderRepo orderRepo;
	
	@Override
	public void saveOrder(Order order) {
		orderRepo.save(order);
		
	}

	@Override
	public Order getOrder(int id) {
		return orderRepo.findById(id).get();
	}

	@Override
	public List<Order> getAllOrders() {
		return orderRepo.findAll();
	}

	

}
