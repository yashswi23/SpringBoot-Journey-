package com.inventory.inventory_System.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.inventory.inventory_System.entity.Order;
import com.inventory.inventory_System.entity.Product;
import com.inventory.inventory_System.handler.InventoryHandler;
import com.inventory.inventory_System.handler.OrderHandler;
@Service
public class OrderProcessing {
	private final OrderHandler orderHandle;
	private final InventoryHandler inventryHandle;
	public OrderProcessing(OrderHandler orderHandle, InventoryHandler inventryHandle, InventoryHandler inventryHandle1) {
		this.orderHandle = orderHandle;
		this.inventryHandle = inventryHandle1;
		
	}
	public OrderHandler getOrderHandle() {
		return orderHandle;
	}
	public InventoryHandler getInventryHandle() {
		return inventryHandle;
	}
	
	//propagation = Deal with how Multiple Transactions Deal with each other.
	//isolation =  (specific to db you are using )  Controls How  one Transactio see the changes made by another transaction
	@Transactional(readOnly = false, propagation= Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED) 
	public Order placeanOrder(Order order) {
		// get product from inventory
		Product product= inventryHandle.getProduct(order.getProductId());
		//validate stock availability < (5)
		if(order.getQuantity()>product.getStockQuantity()) {
			throw new RuntimeException("UnEfficient Stock");
		}
		
		//update total price
		order.setTotalPrice(order.getQuantity()*product.getPrice());
		
		//save order
		Order saveorder = orderHandle.saveOrder(order);
		// update stock in inventory
		UpdateInventory(order, product);
		return saveorder;
		
		
	}
	private void UpdateInventory(Order order, Product product) {
		int availStock = product.getStockQuantity()- order.getQuantity();
		product.setStockQuantity(availStock);
		inventryHandle.updateProductDetails(product);
	}
	
	

}
