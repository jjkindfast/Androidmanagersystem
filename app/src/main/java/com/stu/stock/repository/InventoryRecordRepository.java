package com.stu.stock.repository;

import android.content.Context;

import com.stu.stock.dao.InventoryRecordDao;
import com.stu.stock.db.AppDatabase;
import com.stu.stock.model.InventoryRecord;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class InventoryRecordRepository {
    private InventoryRecordDao recordDao;
    private ExecutorService executorService;

    public InventoryRecordRepository(Context context) {
        AppDatabase database = AppDatabase.getDatabase(context);
        recordDao = database.inventoryRecordDao();
        executorService = Executors.newFixedThreadPool(4);
    }

    public void insertRecord(InventoryRecord record, RecordCallback callback) {
        executorService.execute(() -> {
            long id = recordDao.insertRecord(record);
            if (callback != null) {
                callback.onRecordInserted(id);
            }
        });
    }

    public void insertRecord(InventoryRecord record) {
        executorService.execute(() -> recordDao.insertRecord(record));
    }

    public void updateRecord(InventoryRecord record, RecordCallback callback) {
        executorService.execute(() -> {
            int result = recordDao.updateRecord(record);
            if (callback != null) {
                callback.onRecordUpdated(result);
            }
        });
    }

    public void updateRecord(InventoryRecord record) {
        executorService.execute(() -> recordDao.updateRecord(record));
    }

    public void deleteRecord(InventoryRecord record, RecordCallback callback) {
        executorService.execute(() -> {
            int result = recordDao.deleteRecord(record);
            if (callback != null) {
                callback.onRecordDeleted(result);
            }
        });
    }

    public void deleteRecord(InventoryRecord record) {
        executorService.execute(() -> recordDao.deleteRecord(record));
    }

    public void getRecordById(Long id, RecordCallback callback) {
        executorService.execute(() -> {
            InventoryRecord record = recordDao.getRecordById(id);
            if (callback != null) {
                callback.onRecordReceived(record);
            }
        });
    }

    public InventoryRecord getRecordById(Long id) {
        return recordDao.getRecordById(id);
    }

    public void getAllRecords(RecordListCallback callback) {
        executorService.execute(() -> {
            List<InventoryRecord> records = recordDao.getAllRecords();
            if (callback != null) {
                callback.onRecordListReceived(records);
            }
        });
    }

    public List<InventoryRecord> getAllRecords() {
        return recordDao.getAllRecords();
    }

    public void getRecordsByProductId(Long productId, RecordListCallback callback) {
        executorService.execute(() -> {
            List<InventoryRecord> records = recordDao.getRecordsByProductId(productId);
            if (callback != null) {
                callback.onRecordListReceived(records);
            }
        });
    }

    public List<InventoryRecord> getRecordsByProductId(Long productId) {
        return recordDao.getRecordsByProductId(productId);
    }

    public void getRecordsByType(String type, RecordListCallback callback) {
        executorService.execute(() -> {
            List<InventoryRecord> records = recordDao.getRecordsByType(type);
            if (callback != null) {
                callback.onRecordListReceived(records);
            }
        });
    }

    public List<InventoryRecord> getRecordsByType(String type) {
        return recordDao.getRecordsByType(type);
    }

    public void getRecordsByProductIdAndType(Long productId, String type, RecordListCallback callback) {
        executorService.execute(() -> {
            List<InventoryRecord> records = recordDao.getRecordsByProductIdAndType(productId, type);
            if (callback != null) {
                callback.onRecordListReceived(records);
            }
        });
    }

    public List<InventoryRecord> getRecordsByProductIdAndType(Long productId, String type) {
        return recordDao.getRecordsByProductIdAndType(productId, type);
    }

    // 回调接口
    public interface RecordCallback {
        void onRecordInserted(long id);
        void onRecordUpdated(int result);
        void onRecordDeleted(int result);
        void onRecordReceived(InventoryRecord record);
    }

    public interface RecordListCallback {
        void onRecordListReceived(List<InventoryRecord> records);
    }
}