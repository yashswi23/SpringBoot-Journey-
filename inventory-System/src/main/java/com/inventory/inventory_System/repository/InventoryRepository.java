package com.inventory.inventory_System.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inventory.inventory_System.entity.Product;
@Repository
public interface InventoryRepository extends JpaRepository<Product,Integer> {
}
