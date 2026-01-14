package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Order;
import com.example.demo.Service.OrderService;

@RestController
public class OrderController {
	
	@Autowired
	OrderService orderService;
	
	@PostMapping("order")
	public ResponseEntity<String> saveOrder(@RequestBody Order order)
	{
		orderService.saveOrder(order);
		return new ResponseEntity<String>("order saved", HttpStatus.CREATED);
	}
	
	@GetMapping("getorder/{id}")
	public ResponseEntity<Order> getOrder(@PathVariable int id)
	{
		Order order=orderService.getOrder(id);
		return new ResponseEntity<Order>(order, HttpStatus.OK);
	}
	
	@GetMapping("orders")
	public ResponseEntity<List<Order>> getAllOrders()
	{
		List<Order> list=orderService.getAllOrders();
		return new ResponseEntity<List<Order>>(list, HttpStatus.OK);
	}

}
