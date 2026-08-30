package com.ecommerce.inventoryservice.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ecommerce.inventoryservice.model.Inventory;
import com.ecommerce.inventoryservice.repository.InventoryRepository;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final InventoryRepository inventoryRepository;

    @Override
    public void run(String... args) {
        if (inventoryRepository.count() == 0) {
            inventoryRepository.save(Inventory.builder().skuCode("iphone_15").quantity(100).build());
            inventoryRepository.save(Inventory.builder().skuCode("macbook_pro").quantity(50).build());
            inventoryRepository.save(Inventory.builder().skuCode("airpods").quantity(0).build());
        }
    }
}