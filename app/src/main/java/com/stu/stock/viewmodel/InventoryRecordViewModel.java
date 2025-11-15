package com.stu.stock.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.stu.stock.model.InventoryRecord;
import com.stu.stock.repository.InventoryRecordRepository;

import java.util.List;

public class InventoryRecordViewModel extends AndroidViewModel {
    private InventoryRecordRepository recordRepository;
    private MutableLiveData<List<InventoryRecord>> allRecords = new MutableLiveData<>();
    private MutableLiveData<InventoryRecord> currentRecord = new MutableLiveData<>();

    public InventoryRecordViewModel(@NonNull Application application) {
        super(application);
        recordRepository = new InventoryRecordRepository(application);
    }

    public void insertRecord(InventoryRecord record) {
        recordRepository.insertRecord(record, new InventoryRecordRepository.RecordCallback() {
            @Override
            public void onRecordInserted(long id) {
                // 插入成功后重新加载所有记录
                loadAllRecords();
            }

            @Override
            public void onRecordUpdated(int result) {}

            @Override
            public void onRecordDeleted(int result) {
                // 删除成功后重新加载所有记录
                loadAllRecords();
            }

            @Override
            public void onRecordReceived(InventoryRecord record) {}
        });
    }

    public void updateRecord(InventoryRecord record) {
        recordRepository.updateRecord(record, new InventoryRecordRepository.RecordCallback() {
            @Override
            public void onRecordInserted(long id) {}

            @Override
            public void onRecordUpdated(int result) {
                // 更新成功后重新加载所有记录
                loadAllRecords();
            }

            @Override
            public void onRecordDeleted(int result) {}

            @Override
            public void onRecordReceived(InventoryRecord record) {}
        });
    }

    public void deleteRecord(InventoryRecord record) {
        recordRepository.deleteRecord(record, new InventoryRecordRepository.RecordCallback() {
            @Override
            public void onRecordInserted(long id) {}

            @Override
            public void onRecordUpdated(int result) {}

            @Override
            public void onRecordDeleted(int result) {
                // 删除成功后重新加载所有记录
                loadAllRecords();
            }

            @Override
            public void onRecordReceived(InventoryRecord record) {}
        });
    }

    public void getRecordById(Long id) {
        recordRepository.getRecordById(id, new InventoryRecordRepository.RecordCallback() {
            @Override
            public void onRecordInserted(long id) {}

            @Override
            public void onRecordUpdated(int result) {}

            @Override
            public void onRecordDeleted(int result) {}

            @Override
            public void onRecordReceived(InventoryRecord record) {
                currentRecord.postValue(record);
            }
        });
    }

    public LiveData<InventoryRecord> getCurrentRecord() {
        return currentRecord;
    }

    public void loadAllRecords() {
        recordRepository.getAllRecords(new InventoryRecordRepository.RecordListCallback() {
            @Override
            public void onRecordListReceived(List<InventoryRecord> records) {
                allRecords.postValue(records);
            }
        });
    }

    public LiveData<List<InventoryRecord>> getAllRecords() {
        loadAllRecords();
        return allRecords;
    }

    public void getRecordsByProductId(Long productId) {
        recordRepository.getRecordsByProductId(productId, new InventoryRecordRepository.RecordListCallback() {
            @Override
            public void onRecordListReceived(List<InventoryRecord> records) {
                allRecords.postValue(records);
            }
        });
    }

    public void getRecordsByType(String type) {
        recordRepository.getRecordsByType(type, new InventoryRecordRepository.RecordListCallback() {
            @Override
            public void onRecordListReceived(List<InventoryRecord> records) {
                allRecords.postValue(records);
            }
        });
    }

    public void getRecordsByProductIdAndType(Long productId, String type) {
        recordRepository.getRecordsByProductIdAndType(productId, type, new InventoryRecordRepository.RecordListCallback() {
            @Override
            public void onRecordListReceived(List<InventoryRecord> records) {
                allRecords.postValue(records);
            }
        });
    }
}