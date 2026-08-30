package com.ecommerce.inventoryservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.inventoryservice.dto.InventoryRequest;
import com.ecommerce.inventoryservice.dto.InventoryResponse;
import com.ecommerce.inventoryservice.service.InventoryService;

import java.util.List;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    // Fastify Gateway Route: GET /api/inventory?skuCode=sku1&skuCode=sku2
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<InventoryResponse> isInStock(@RequestParam List<String> skuCode) {
        return inventoryService.isInStock(skuCode);
    }

    // Called by order-service when an order is placed
    @PostMapping("/reduce")
    @ResponseStatus(HttpStatus.OK)
    public boolean reduceStock(@RequestBody List<InventoryRequest> items) {
        return inventoryService.reduceStock(items);
    }
}