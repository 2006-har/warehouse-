package com.example.warehouse.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.warehouse.entity.Inventory;
import com.example.warehouse.repository.InventoryRepository;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository repo;

    public Inventory saveInventory(Inventory inventory){

        if(inventory.getQuantity()==0)
            inventory.setStockStatus("Out of Stock");

        else if(inventory.getQuantity()<10)
            inventory.setStockStatus("Low Stock");

        else
            inventory.setStockStatus("In Stock");

        return repo.save(inventory);
    }

    public List<Inventory> getAllInventory(){
        return repo.findAll();
    }

    public void deleteInventory(Long id){
        repo.deleteById(id);
    }

    public List<Inventory> searchProduct(String name){
        return repo.findByProductNameContainingIgnoreCase(name);
    }

    public List<Inventory> filterStatus(String status){
        return repo.findByStockStatus(status);
    }
}