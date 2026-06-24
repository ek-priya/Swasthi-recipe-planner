package com.swasthi.backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.swasthi.backend.model.Inventory;

public interface InventoryRepository extends MongoRepository<Inventory, String> {
}