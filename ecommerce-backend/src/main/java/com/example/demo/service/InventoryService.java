package com.example.demo.service;

import com.example.demo.entity.Inventory;

import java.util.List;

public interface InventoryService {

    // Add Inventory
    Inventory addInventory(Inventory inventory);

    // Get All Inventory
    List<Inventory> getAllInventory();

    // Get Inventory By ID
    Inventory getInventoryById(Long id);

    // Get Inventory By Product ID
    Inventory getInventoryByProductId(Long productId);

    // Update Inventory
    Inventory updateInventory(Long id, Inventory inventory);

    // Delete Inventory
    void deleteInventory(Long id);
}