package com.inventory.inventory_System.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventory.inventory_System.entity.Order;
import com.inventory.inventory_System.service.OrderProcessing;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/orders")
public class OrderProcessingController {
	
	private final OrderProcessing orderProcessService;
	public OrderProcessingController(OrderProcessing orderProcessService ) {
		this.orderProcessService= orderProcessService;
	}
	 @PostMapping
	    public ResponseEntity<?> placeOrder(@RequestBody Order order) {
			return ResponseEntity.ok(orderProcessService.placeanOrder(order));
	    }
	 public OrderProcessing getOrderProcessService() {
		return orderProcessService;
	 }
}
