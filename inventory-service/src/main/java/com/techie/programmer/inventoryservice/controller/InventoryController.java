package com.techie.programmer.inventoryservice.controller;

import com.techie.programmer.inventoryservice.model.Inventory;
import com.techie.programmer.inventoryservice.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
    @Autowired
    private InventoryService inventoryService;

    @PostMapping("/addInventory")
    public ResponseEntity<Inventory> addInventory(@RequestBody Inventory inventory) {
        return ResponseEntity.ok(inventoryService.addInventory(inventory));
    }

    @GetMapping("/getInventory/{skuCode}")
    public ResponseEntity<Inventory> getInventory(@PathVariable String skuCode) {
    return ResponseEntity.ok(inventoryService.getInventoryBySkuCode(skuCode));
    }
}
