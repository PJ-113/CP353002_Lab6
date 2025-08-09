package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.Customer;
import com.example.services.CustomerService;

@RestController
@RequestMapping("/constructor")
public class ConstructorInjectCustomerController3 {
	
	private CustomerService customerService;
	@Autowired
	public ConstructorInjectCustomerController3(CustomerService customerService) {
		this.customerService=customerService;
	}
	
	@GetMapping("/{id}")
	public String getCustomerById(@PathVariable Long id) {
		Customer cust = customerService.getCustomerById(id);
		return "Setter Injection: Id:"+cust.getId() + ", Name:" +cust.getName();
	}
	
	@GetMapping("/{id}/{name}")
	public String getCustomerById(@PathVariable Long id,@PathVariable String name) {
		Customer cust = customerService.getCustomerByIdName(id,name);
		return "Setter Injection: Id:"+cust.getId() + ", Name:" +cust.getName();
	}
	@GetMapping("/CustomerList")
	public List <Customer> List(){	
		return customerService.getCustomerList();
	}

}
