package com.stu.stock.repository;

import android.content.Context;

import com.stu.stock.dao.InboundDao;
import com.stu.stock.dao.InventoryDao;
import com.stu.stock.dao.OutboundDao;
import com.stu.stock.db.AppDatabase;
import com.stu.stock.model.Inbound;
import com.stu.stock.model.Outbound;
import com.stu.stock.model.Inventory;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class OutboundRepository {
    private OutboundDao outboundDao;
    private InventoryDao inventoryDao;
    private InboundDao inboundDao;
    private ExecutorService executorService;

    public OutboundRepository(Context context) {
        AppDatabase database = AppDatabase.getDatabase(context);
        outboundDao = database.outboundDao();
        inventoryDao = database.inventoryDao();
        inboundDao = database.inboundDao();
        executorService = Executors.newFixedThreadPool(4);
    }

    public void insertOutbound(Outbound outbound) {
        executorService.execute(() -> outboundDao.insertOutbound(outbound));
    }

    public void updateOutbound(Outbound outbound) {
        executorService.execute(() -> outboundDao.updateOutbound(outbound));
    }

    public void deleteOutbound(Outbound outbound) {
        executorService.execute(() -> outboundDao.deleteOutbound(outbound));
    }

    public Outbound getOutboundById(Long id) {
        return outboundDao.getOutboundById(id);
    }

    public List<Outbound> getAllOutbounds() {
        return outboundDao.getAllOutbounds();
    }

    public List<Outbound> getOutboundsByProductId(Long productId) {
        return outboundDao.getOutboundsByProductId(productId);
    }

    public List<Outbound> getOutboundsByStatus(Integer status) {
        return outboundDao.getOutboundsByStatus(status);
    }

    // 确认出库并更新库存
    public boolean confirmOutbound(Outbound outbound) {
        // 检查库存是否足够
        if (!isStockSufficient(outbound.getProductId(), outbound.getQuantity())) {
            return false; // 库存不足，不能出库
        }

        executorService.execute(() -> {
            // 更新出库状态
            outbound.setStatus(1); // 已确认
            outboundDao.updateOutbound(outbound);

            // 更新库存
            updateInventoryForOutbound(outbound);
        });

        return true;
    }

    // 检查库存是否足够
    private boolean isStockSufficient(Long productId, Integer quantity) {
        Inventory inventory = inventoryDao.getInventoryByProductId(productId);
        if (inventory == null) {
            return false; // 没有库存记录
        }
        return inventory.getQuantity() >= quantity; // 库存数量是否足够
    }

    // 更新库存（出库）
    private void updateInventoryForOutbound(Outbound outbound) {
        Inventory inventory = inventoryDao.getInventoryByProductId(outbound.getProductId());
        if (inventory != null) {
            // 更新库存数量
            inventory.setQuantity(inventory.getQuantity() - outbound.getQuantity());
            inventoryDao.updateInventory(inventory);
        }
    }

    // 计算出库业务的利润（出库价格-入库价格）
    public double calculateProfit(Outbound outbound) {
        // 获取出库价格
        double outboundPrice = outbound.getPrice() != null ? outbound.getPrice() : 0.0;

        // 获取该商品的平均入库价格
        double averageInboundPrice = calculateAverageInboundPrice(outbound.getProductId());

        // 计算利润 = (出库价格 - 平均入库价格) * 数量
        return (outboundPrice - averageInboundPrice) * outbound.getQuantity();
    }

    // 计算商品的平均入库价格
    private double calculateAverageInboundPrice(Long productId) {
        List<Inbound> inbounds = inboundDao.getInboundsByProductId(productId);
        if (inbounds.isEmpty()) {
            return 0.0;
        }

        double totalValue = 0.0;
        int totalQuantity = 0;

        for (Inbound inbound : inbounds) {
            if (inbound.getPrice() != null && inbound.getQuantity() != null) {
                totalValue += inbound.getPrice() * inbound.getQuantity();
                totalQuantity += inbound.getQuantity();
            }
        }

        return totalQuantity > 0 ? totalValue / totalQuantity : 0.0;
    }
}