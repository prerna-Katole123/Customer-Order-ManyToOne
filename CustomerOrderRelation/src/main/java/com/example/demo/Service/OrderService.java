package com.example.demo.Service;

import java.util.List;

import com.example.demo.Entity.Order;

public interface OrderService {

	public void saveOrder(Order order);
	
	public Order getOrder(int id);
	
	public List<Order> getAllOrders();
	
	
}
