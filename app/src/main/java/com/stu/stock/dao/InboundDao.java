package com.stu.stock.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import com.stu.stock.model.Inbound;

import java.util.List;

@Dao
public interface InboundDao {
    @Query("SELECT * FROM inbounds")
    List<Inbound> getAllInbounds();

    @Query("SELECT * FROM inbounds WHERE id = :id LIMIT 1")
    Inbound getInboundById(Long id);

    @Query("SELECT * FROM inbounds WHERE productId = :productId")
    List<Inbound> getInboundsByProductId(Long productId);

    @Query("SELECT * FROM inbounds WHERE status = :status")
    List<Inbound> getInboundsByStatus(Integer status);

    @Insert
    long insertInbound(Inbound inbound);

    @Update
    int updateInbound(Inbound inbound);

    @Delete
    int deleteInbound(Inbound inbound);
}