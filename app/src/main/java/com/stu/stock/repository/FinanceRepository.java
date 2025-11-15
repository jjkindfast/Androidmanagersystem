package com.stu.stock.repository;

import android.content.Context;

import com.stu.stock.dao.InboundDao;
import com.stu.stock.dao.OutboundDao;
import com.stu.stock.dao.InventoryRecordDao;
import com.stu.stock.db.AppDatabase;
import com.stu.stock.model.Inbound;
import com.stu.stock.model.Outbound;
import com.stu.stock.model.InventoryRecord;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FinanceRepository {
    private InboundDao inboundDao;
    private OutboundDao outboundDao;
    private InventoryRecordDao inventoryRecordDao;
    private ExecutorService executorService;

    public FinanceRepository(Context context) {
        AppDatabase database = AppDatabase.getDatabase(context);
        inboundDao = database.inboundDao();
        outboundDao = database.outboundDao();
        inventoryRecordDao = database.inventoryRecordDao();
        executorService = Executors.newFixedThreadPool(4);
    }

    // 获取所有入库记录（基于InventoryRecord）
    public List<InventoryRecord> getInboundRecords() {
        return inventoryRecordDao.getRecordsByType("INBOUND");
    }

    // 获取所有出库记录（基于InventoryRecord）
    public List<InventoryRecord> getOutboundRecords() {
        return inventoryRecordDao.getRecordsByType("OUTBOUND");
    }

    // 计算总收入（所有出库记录的总价值）
    // 收入 = 出库数量 × 出库价格
    public double calculateTotalIncome() {
        List<InventoryRecord> outboundRecords = getOutboundRecords();
        double totalIncome = 0.0;
        
        for (InventoryRecord record : outboundRecords) {
            if (record.getPrice() != null && record.getQuantity() != null) {
                totalIncome += record.getPrice() * record.getQuantity();
            }
        }
        
        return totalIncome;
    }

    // 计算总支出（所有入库记录的总价值）
    // 支出 = 入库数量 × 入库价格
    public double calculateTotalExpense() {
        List<InventoryRecord> inboundRecords = getInboundRecords();
        double totalExpense = 0.0;
        
        for (InventoryRecord record : inboundRecords) {
            if (record.getPrice() != null && record.getQuantity() != null) {
                totalExpense += record.getPrice() * record.getQuantity();
            }
        }
        
        return totalExpense;
    }

    // 计算净利润
    // 净利润 = 总收入 - 总支出
    // 即：(出库数量 × 出库价格) - (入库数量 × 入库价格)
    public double calculateNetProfit() {
        return calculateTotalIncome() - calculateTotalExpense();
    }
}