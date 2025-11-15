package com.stu.stock.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import com.stu.stock.model.InventoryRecord;

import java.util.List;

@Dao
public interface InventoryRecordDao {
    @Query("SELECT * FROM inventory_records")
    List<InventoryRecord> getAllRecords();

    @Query("SELECT * FROM inventory_records WHERE id = :id LIMIT 1")
    InventoryRecord getRecordById(Long id);

    @Query("SELECT * FROM inventory_records WHERE productId = :productId")
    List<InventoryRecord> getRecordsByProductId(Long productId);

    @Query("SELECT * FROM inventory_records WHERE type = :type")
    List<InventoryRecord> getRecordsByType(String type);

    @Query("SELECT * FROM inventory_records WHERE productId = :productId AND type = :type")
    List<InventoryRecord> getRecordsByProductIdAndType(Long productId, String type);

    @Insert
    long insertRecord(InventoryRecord record);

    @Update
    int updateRecord(InventoryRecord record);

    @Delete
    int deleteRecord(InventoryRecord record);
}