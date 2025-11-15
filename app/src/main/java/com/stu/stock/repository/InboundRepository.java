package com.stu.stock.repository;

import android.content.Context;

import com.stu.stock.dao.InboundDao;
import com.stu.stock.dao.InventoryDao;
import com.stu.stock.db.AppDatabase;
import com.stu.stock.model.Inbound;
import com.stu.stock.model.Inventory;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class InboundRepository {
    private InboundDao inboundDao;
    private InventoryDao inventoryDao;
    private ExecutorService executorService;

    public InboundRepository(Context context) {
        AppDatabase database = AppDatabase.getDatabase(context);
        inboundDao = database.inboundDao();
        inventoryDao = database.inventoryDao();
        executorService = Executors.newFixedThreadPool(4);
    }

    public void insertInbound(Inbound inbound) {
        executorService.execute(() -> {
            // 插入入库记录
            inboundDao.insertInbound(inbound);
            
            // 更新库存
            updateInventoryForInbound(inbound);
        });
    }

    public void updateInbound(Inbound inbound) {
        executorService.execute(() -> inboundDao.updateInbound(inbound));
    }

    public void deleteInbound(Inbound inbound) {
        executorService.execute(() -> inboundDao.deleteInbound(inbound));
    }

    public Inbound getInboundById(Long id) {
        return inboundDao.getInboundById(id);
    }

    public List<Inbound> getAllInbounds() {
        return inboundDao.getAllInbounds();
    }

    public List<Inbound> getInboundsByProductId(Long productId) {
        return inboundDao.getInboundsByProductId(productId);
    }

    public List<Inbound> getInboundsByStatus(Integer status) {
        return inboundDao.getInboundsByStatus(status);
    }

    // 确认入库并更新库存
    public void confirmInbound(Inbound inbound) {
        executorService.execute(() -> {
            // 更新入库状态
            inbound.setStatus(1); // 已确认
            inboundDao.updateInbound(inbound);
            
            // 更新库存
            updateInventoryForInbound(inbound);
        });
    }

    // 更新库存（入库）
    private void updateInventoryForInbound(Inbound inbound) {
        Inventory inventory = inventoryDao.getInventoryByProductId(inbound.getProductId());
        if (inventory == null) {
            // 如果库存记录不存在，创建新的库存记录
            inventory = new Inventory(inbound.getProductId(), inbound.getQuantity());
            inventoryDao.insertInventory(inventory);
        } else {
            // 如果库存记录存在，更新库存数量
            inventory.setQuantity(inventory.getQuantity() + inbound.getQuantity());
            inventoryDao.updateInventory(inventory);
        }
    }
}