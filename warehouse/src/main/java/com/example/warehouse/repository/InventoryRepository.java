package com.example.warehouse.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.warehouse.entity.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    List<Inventory> findByProductNameContainingIgnoreCase(String productName);

    List<Inventory> findByStockStatus(String status);
}