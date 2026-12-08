package com.techie.programmer.inventoryservice.service;

import com.techie.programmer.inventoryservice.model.Inventory;

public interface InventoryService {
    public Inventory addInventory(Inventory inventory);

    public Inventory getInventoryBySkuCode(String skuCode);
}
