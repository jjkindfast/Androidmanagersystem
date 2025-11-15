package com.stu.stock.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import com.stu.stock.model.Inventory;

import java.util.List;

@Dao
public interface InventoryDao {
    @Query("SELECT * FROM inventory")
    List<Inventory> getAllInventory();

    @Query("SELECT * FROM inventory WHERE productId = :productId LIMIT 1")
    Inventory getInventoryByProductId(Long productId);

    @Query("SELECT * FROM inventory WHERE quantity <= (SELECT warningThreshold FROM products WHERE id = productId)")
    List<Inventory> getLowStockItems();

    @Insert
    long insertInventory(Inventory inventory);

    @Update
    int updateInventory(Inventory inventory);

    @Delete
    int deleteInventory(Inventory inventory);
}