package com.ecommerce.inventoryservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.inventoryservice.dto.InventoryRequest;
import com.ecommerce.inventoryservice.dto.InventoryResponse;
import com.ecommerce.inventoryservice.model.Inventory;
import com.ecommerce.inventoryservice.repository.InventoryRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    @Transactional(readOnly = true)
    public List<InventoryResponse> isInStock(List<String> skuCodes) {
        log.info("Checking inventory stock for items: {}", skuCodes);
        return inventoryRepository.findBySkuCodeIn(skuCodes).stream()
                .map(inventory -> InventoryResponse.builder()
                        .skuCode(inventory.getSkuCode())
                        .isInStock(inventory.getQuantity() > 0)
                        .quantity(inventory.getQuantity())
                        .build())
                .toList();
    }

    @Transactional
    public boolean reduceStock(List<InventoryRequest> items) {
        log.info("Deducting inventory for order items");
        for (InventoryRequest item : items) {
            Inventory inventory = inventoryRepository.findBySkuCode(item.getSkuCode())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + item.getSkuCode()));

            if (inventory.getQuantity() < item.getQuantity()) {
                log.error("Insufficient stock for SKU: {}", item.getSkuCode());
                throw new RuntimeException("Insufficient stock for: " + item.getSkuCode());
            }

            inventory.setQuantity(inventory.getQuantity() - item.getQuantity());
            inventoryRepository.save(inventory);
        }
        return true;
    }
}