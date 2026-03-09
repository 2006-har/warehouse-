package com.example.warehouse.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.warehouse.entity.Inventory;
import com.example.warehouse.service.InventoryService;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin("*")
public class InventoryController {

    @Autowired
    private InventoryService service;

    @PostMapping
    public Inventory addInventory(@RequestBody Inventory inventory){
        return service.saveInventory(inventory);
    }

    @GetMapping
    public List<Inventory> getAll(){
        return service.getAllInventory();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.deleteInventory(id);
    }

    @GetMapping("/search/{name}")
    public List<Inventory> search(@PathVariable String name){
        return service.searchProduct(name);
    }

    @GetMapping("/status/{status}")
    public List<Inventory> filter(@PathVariable String status){
        return service.filterStatus(status);
    }
}