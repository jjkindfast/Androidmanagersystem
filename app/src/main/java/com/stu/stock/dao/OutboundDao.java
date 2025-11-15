package com.stu.stock.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import com.stu.stock.model.Outbound;

import java.util.List;

@Dao
public interface OutboundDao {
    @Query("SELECT * FROM outbounds")
    List<Outbound> getAllOutbounds();

    @Query("SELECT * FROM outbounds WHERE id = :id LIMIT 1")
    Outbound getOutboundById(Long id);

    @Query("SELECT * FROM outbounds WHERE productId = :productId")
    List<Outbound> getOutboundsByProductId(Long productId);

    @Query("SELECT * FROM outbounds WHERE status = :status")
    List<Outbound> getOutboundsByStatus(Integer status);

    @Insert
    long insertOutbound(Outbound outbound);

    @Update
    int updateOutbound(Outbound outbound);

    @Delete
    int deleteOutbound(Outbound outbound);
}