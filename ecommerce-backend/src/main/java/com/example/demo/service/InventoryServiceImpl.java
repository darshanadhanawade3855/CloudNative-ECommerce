package com.example.demo.service;

import com.example.demo.entity.Inventory;
import com.example.demo.exception.InventoryNotFoundException;
import com.example.demo.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    // Add Inventory
    @Override
    public Inventory addInventory(Inventory inventory) {
        return inventoryRepository.save(inventory);
    }

    // Get All Inventory
    @Override
    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    // Get Inventory By ID
    @Override
    public Inventory getInventoryById(Long id) {

        return inventoryRepository.findById(id)
                .orElseThrow(() ->
                        new InventoryNotFoundException("Inventory not found with ID: " + id));
    }

    // Get Inventory By Product ID
    @Override
    public Inventory getInventoryByProductId(Long productId) {

        return inventoryRepository.findByProductId(productId)
                .orElseThrow(() ->
                        new InventoryNotFoundException("Inventory not found for Product ID: " + productId));
    }

    // Update Inventory
    @Override
    public Inventory updateInventory(Long id, Inventory inventory) {

        Inventory existingInventory = inventoryRepository.findById(id)
                .orElseThrow(() ->
                        new InventoryNotFoundException("Inventory not found with ID: " + id));

        existingInventory.setProductId(inventory.getProductId());
        existingInventory.setStock(inventory.getStock());

        return inventoryRepository.save(existingInventory);
    }

    // Delete Inventory
    @Override
    public void deleteInventory(Long id) {

        Inventory existingInventory = inventoryRepository.findById(id)
                .orElseThrow(() ->
                        new InventoryNotFoundException("Inventory not found with ID: " + id));

        inventoryRepository.delete(existingInventory);
    }
}