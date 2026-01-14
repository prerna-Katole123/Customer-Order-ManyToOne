package com.example.demo.Dto;

import java.util.List;

import com.example.demo.Entity.Order;

public class CustomerDto {
private String name;
private String address;
private List<Order> orders;
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public List<Order> getOrders() {
	return orders;
}
public void setOrders(List<Order> orders) {
	this.orders = orders;
}

}
