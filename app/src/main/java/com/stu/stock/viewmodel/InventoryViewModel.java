package com.stu.stock.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

import com.stu.stock.model.Inventory;
import com.stu.stock.repository.InventoryRepository;

import java.util.List;

public class InventoryViewModel extends AndroidViewModel {
    private InventoryRepository inventoryRepository;

    public InventoryViewModel(@NonNull Application application) {
        super(application);
        inventoryRepository = new InventoryRepository(application);
    }

    public void insertInventory(Inventory inventory) {
        inventoryRepository.insertInventory(inventory);
    }

    public void updateInventory(Inventory inventory) {
        inventoryRepository.updateInventory(inventory);
    }

    public void deleteInventory(Inventory inventory) {
        inventoryRepository.deleteInventory(inventory);
    }

    public Inventory getInventoryByProductId(Long productId) {
        return inventoryRepository.getInventoryByProductId(productId);
    }

    public List<Inventory> getAllInventory() {
        return inventoryRepository.getAllInventory();
    }

    public List<Inventory> getLowStockItems() {
        return inventoryRepository.getLowStockItems();
    }

    public double calculateInventoryValue() {
        return inventoryRepository.calculateInventoryValue();
    }

    public boolean isLowStock(Long productId) {
        return inventoryRepository.isLowStock(productId);
    }
}