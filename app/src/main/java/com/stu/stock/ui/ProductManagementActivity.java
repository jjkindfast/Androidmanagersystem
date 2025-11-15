package com.stu.stock.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.card.MaterialCardView;
import com.stu.stock.R;
import com.stu.stock.ui.fragment.ProductListFragment;
import com.stu.stock.ui.fragment.ProductAddFragment;
import com.stu.stock.ui.fragment.ProductManagementFragment;
import com.stu.stock.model.Product;

public class ProductManagementActivity extends AppCompatActivity implements ProductManagementFragment.ProductManagementListener {
    private static final int ADD_PRODUCT_REQUEST = 1001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_management);
        
        // 设置Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        
        // 设置标题栏返回按钮
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("商品管理");
        }
        
        // 默认显示商品列表
        if (savedInstanceState == null) {
            loadFragment(new ProductListFragment());
        }
    }
    
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_product_management, menu);
        return true;
    }
    
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int itemId = item.getItemId();
        
        if (itemId == android.R.id.home) {
            onBackPressed();
            return true;
        } else if (itemId == R.id.action_add_product) {
            // 启动新的Activity来添加商品
            Intent intent = new Intent(this, AddProductActivity.class);
            startActivityForResult(intent, ADD_PRODUCT_REQUEST);
            return true;
        } else {
            return super.onOptionsItemSelected(item);
        }
    }
    
    private void loadFragment(androidx.fragment.app.Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
    }
    
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
    
    // 实现ProductManagementListener接口的方法
    @Override
    public void onViewProductDetail(Product product) {
        // 在ProductManagementActivity中，我们直接加载商品详情Fragment
        // 创建商品详情Fragment并传递商品数据
        androidx.fragment.app.Fragment detailFragment = new com.stu.stock.ui.fragment.ProductDetailFragment();
        Bundle args = new Bundle();
        args.putSerializable("product", product);
        detailFragment.setArguments(args);
        
        // 加载Fragment
        loadFragment(detailFragment);
    }
    
    @Override
    public void onAddProduct() {
        // 启动新的Activity来添加商品
        Intent intent = new Intent(this, AddProductActivity.class);
        startActivityForResult(intent, ADD_PRODUCT_REQUEST);
    }
    
    @Override
    public void onEditProduct(Product product) {
        // 创建商品编辑Fragment并传递商品数据
        androidx.fragment.app.Fragment editFragment = new com.stu.stock.ui.fragment.ProductEditFragment();
        Bundle args = new Bundle();
        args.putSerializable("product", product);
        editFragment.setArguments(args);
        
        // 加载Fragment
        loadFragment(editFragment);
    }
    
    @Override
    public void onBackToProductList() {
        // 返回到商品列表
        loadFragment(new ProductListFragment());
    }
    
    @Override
    public void onBackToProductDetail(Product product) {
        onViewProductDetail(product);
    }
    
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == ADD_PRODUCT_REQUEST) {
            if (resultCode == RESULT_OK) {
                // 商品添加成功，刷新商品列表
                loadFragment(new ProductListFragment());
            }
        }
    }
}