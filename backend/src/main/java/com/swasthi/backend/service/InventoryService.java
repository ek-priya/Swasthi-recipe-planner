package com.swasthi.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.swasthi.backend.model.Inventory;
import com.swasthi.backend.repository.InventoryRepository;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    public Inventory addInventoryItem(Inventory inventory) {
        return inventoryRepository.save(inventory);
    }

    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    public Optional<Inventory> getInventoryById(String id) {
        return inventoryRepository.findById(id);
    }

    public Inventory updateInventory(String id, Inventory updatedInventory) {
        updatedInventory.setId(id);
        return inventoryRepository.save(updatedInventory);
    }

    public void deleteInventory(String id) {
        inventoryRepository.deleteById(id);
    }
}