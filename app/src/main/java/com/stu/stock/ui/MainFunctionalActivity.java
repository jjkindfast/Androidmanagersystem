package com.stu.stock.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.stu.stock.R;
import com.stu.stock.ui.fragment.InboundManagementFragment;
import com.stu.stock.ui.fragment.OutboundManagementFragment;
import com.stu.stock.ui.fragment.InventoryRecordFragment;
import com.stu.stock.ui.fragment.InventoryQueryFragment;
import com.stu.stock.ui.fragment.ProductHomeFragment;
import com.stu.stock.ui.fragment.ProfileFragment;
import com.stu.stock.ui.fragment.StockWarningFragment;
import com.stu.stock.viewmodel.UserViewModel;
import com.stu.stock.model.Product;

public class MainFunctionalActivity extends AppCompatActivity implements ProductHomeFragment.OnHomeFragmentInteractionListener {
    private UserViewModel userViewModel;
    private BottomNavigationView bottomNavigationView;
    private Fragment currentFragment;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_functional);

        // 初始化ViewModel
        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        // 初始化Toolbar
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        
        // 启用返回按钮
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        // 初始化底部导航栏
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        
        // 设置默认Fragment为首页
        if (savedInstanceState == null) {
            currentFragment = new ProductHomeFragment();
            loadFragment(currentFragment);
        }
        
        // 设置底部导航栏监听器
        bottomNavigationView.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment selectedFragment = null;
                
                // 使用if-else代替switch避免编译错误
                if (item.getItemId() == R.id.nav_home) {
                    selectedFragment = new ProductHomeFragment();
                } else if (item.getItemId() == R.id.nav_inventory) {
                    selectedFragment = new InventoryQueryFragment();
                } else if (item.getItemId() == R.id.nav_profile) {
                    selectedFragment = new ProfileFragment();
                }
                
                if (selectedFragment != null) {
                    currentFragment = selectedFragment;
                    loadFragment(selectedFragment);
                    return true;
                }
                
                return false;
            }
        });
    }
    
    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
    }
    
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            // 处理返回按钮点击事件
            handleBackNavigation();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    
    @Override
    public void onBackPressed() {
        // 如果当前Fragment是首页，则执行默认的返回操作
        if (currentFragment instanceof ProductHomeFragment) {
            super.onBackPressed();
        } else if (currentFragment instanceof InboundManagementFragment || 
                   currentFragment instanceof OutboundManagementFragment ||
                   currentFragment instanceof InventoryRecordFragment ||
                   currentFragment instanceof StockWarningFragment) {
            // 如果当前Fragment是功能Fragment，则返回到首页
            currentFragment = new ProductHomeFragment();
            loadFragment(currentFragment);
            // 重置底部导航栏选中项为首页
            bottomNavigationView.setSelectedItemId(R.id.nav_home);
        } else {
            super.onBackPressed();
        }
    }
    
    private void handleBackNavigation() {
        onBackPressed(); // 调用onBackPressed处理逻辑
    }
    
    // 启动商品管理Activity的方法
    public void startProductManagement() {
        Intent intent = new Intent(this, ProductManagementActivity.class);
        startActivity(intent);
    }
    
    // 实现ProductHomeFragment的接口方法
    @Override
    public void onInboundManagementSelected() {
        // 切换到入库管理Fragment
        currentFragment = new InboundManagementFragment();
        loadFragment(currentFragment);
        // 更新Toolbar标题
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("入库管理");
        }
    }
    
    @Override
    public void onOutboundManagementSelected() {
        // 切换到出库管理Fragment
        currentFragment = new OutboundManagementFragment();
        loadFragment(currentFragment);
        // 更新Toolbar标题
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("出库管理");
        }
    }
    
    @Override
    public void onRecordQuerySelected() {
        // 切换到记录查询Fragment
        currentFragment = new InventoryRecordFragment();
        loadFragment(currentFragment);
        // 更新Toolbar标题
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("记录查询");
        }
    }
    
    @Override
    public void onStockWarningSelected() {
        // 切换到库存预警Fragment
        currentFragment = new StockWarningFragment();
        loadFragment(currentFragment);
        // 更新Toolbar标题
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("库存预警");
        }
    }
}