package com.stu.stock.repository;

import android.content.Context;

import com.stu.stock.dao.InventoryDao;
import com.stu.stock.dao.ProductDao;
import com.stu.stock.db.AppDatabase;
import com.stu.stock.model.Inventory;
import com.stu.stock.model.Product;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class InventoryRepository {
    private InventoryDao inventoryDao;
    private ProductDao productDao;
    private ExecutorService executorService;

    public InventoryRepository(Context context) {
        AppDatabase database = AppDatabase.getDatabase(context);
        inventoryDao = database.inventoryDao();
        productDao = database.productDao();
        executorService = Executors.newFixedThreadPool(4);
    }

    public void insertInventory(Inventory inventory) {
        executorService.execute(() -> inventoryDao.insertInventory(inventory));
    }

    public void updateInventory(Inventory inventory) {
        executorService.execute(() -> inventoryDao.updateInventory(inventory));
    }

    public void deleteInventory(Inventory inventory) {
        executorService.execute(() -> inventoryDao.deleteInventory(inventory));
    }

    public Inventory getInventoryByProductId(Long productId) {
        return inventoryDao.getInventoryByProductId(productId);
    }

    public List<Inventory> getAllInventory() {
        return inventoryDao.getAllInventory();
    }

    // 获取库存预警商品
    public List<Inventory> getLowStockItems() {
        return inventoryDao.getLowStockItems();
    }

    // 计算库存价值
    public double calculateInventoryValue() {
        List<Inventory> inventoryList = inventoryDao.getAllInventory();
        double totalValue = 0.0;

        for (Inventory inventory : inventoryList) {
            Product product = productDao.getProductById(inventory.getProductId());
            // 由于已经删除了销售价格字段，这里我们使用一个默认值0或者跳过计算
            // 在实际应用中，你可能需要重新考虑如何计算库存价值
            if (product != null && inventory.getQuantity() != null) {
                // 这里我们使用0作为默认价值，或者你可以根据需要实现其他计算方式
                totalValue += 0 * inventory.getQuantity();
            }
        }

        return totalValue;
    }

    // 检查库存预警
    public boolean isLowStock(Long productId) {
        Inventory inventory = inventoryDao.getInventoryByProductId(productId);
        if (inventory == null) {
            return true; // 没有库存记录，视为库存不足
        }

        Product product = productDao.getProductById(productId);
        if (product == null || product.getWarningThreshold() == null) {
            return false; // 没有商品信息或没有设置预警阈值
        }

        return inventory.getQuantity() <= product.getWarningThreshold();
    }
}