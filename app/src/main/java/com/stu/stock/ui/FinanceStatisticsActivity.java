package com.stu.stock.ui;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;

import com.stu.stock.R;
import com.stu.stock.viewmodel.FinanceViewModel;

public class FinanceStatisticsActivity extends AppCompatActivity {
    private FinanceViewModel financeViewModel;
    private TextView tvTotalIncome, tvTotalExpense, tvNetProfit, tvNoData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_finance_statistics);
        
        // 初始化Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        
        // 启用返回按钮
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("财务统计");
        }
        
        // 初始化ViewModel
        financeViewModel = new ViewModelProvider(this).get(FinanceViewModel.class);
        
        // 初始化UI组件
        initUI();
        
        // 加载财务数据
        loadFinanceData();
    }
    
    private void initUI() {
        tvTotalIncome = findViewById(R.id.tv_total_income);
        tvTotalExpense = findViewById(R.id.tv_total_expense);
        tvNetProfit = findViewById(R.id.tv_net_profit);
        tvNoData = findViewById(R.id.tv_no_data);
    }
    
    private void loadFinanceData() {
        // 观察总收入
        financeViewModel.getTotalIncome().observe(this, income -> {
            if (income != null) {
                tvTotalIncome.setText(String.format("总收入：¥%.2f", income));
            }
        });
        
        // 观察总支出
        financeViewModel.getTotalExpense().observe(this, expense -> {
            if (expense != null) {
                tvTotalExpense.setText(String.format("总支出：¥%.2f", expense));
            }
        });
        
        // 观察净利润
        financeViewModel.getNetProfit().observe(this, profit -> {
            if (profit != null) {
                tvNetProfit.setText(String.format("净利润：¥%.2f", profit));
                // 根据净利润正负值设置颜色
                if (profit >= 0) {
                    tvNetProfit.setTextColor(getResources().getColor(R.color.text_primary));
                } else {
                    tvNetProfit.setTextColor(getResources().getColor(R.color.red_500));
                }
            }
        });
        
        // 加载数据
        financeViewModel.loadFinanceData();
    }
    
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}