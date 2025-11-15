package com.stu.stock.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.stu.stock.repository.FinanceRepository;

public class FinanceViewModel extends AndroidViewModel {
    private FinanceRepository financeRepository;
    private MutableLiveData<Double> totalIncome = new MutableLiveData<>();
    private MutableLiveData<Double> totalExpense = new MutableLiveData<>();
    private MutableLiveData<Double> netProfit = new MutableLiveData<>();

    public FinanceViewModel(@NonNull Application application) {
        super(application);
        financeRepository = new FinanceRepository(application);
    }

    public void loadFinanceData() {
        // 在后台线程中计算财务数据
        new Thread(() -> {
            double income = financeRepository.calculateTotalIncome();
            double expense = financeRepository.calculateTotalExpense();
            double profit = financeRepository.calculateNetProfit();

            // 在主线程中更新LiveData
            totalIncome.postValue(income);
            totalExpense.postValue(expense);
            netProfit.postValue(profit);
        }).start();
    }

    public LiveData<Double> getTotalIncome() {
        return totalIncome;
    }

    public LiveData<Double> getTotalExpense() {
        return totalExpense;
    }

    public LiveData<Double> getNetProfit() {
        return netProfit;
    }
}