package com.stu.stock.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.appbar.MaterialToolbar;
import com.stu.stock.R;
import com.stu.stock.model.Product;

public class ProductManagementFragment extends Fragment {
    private static final String ARG_PRODUCT = "product";
    private MaterialToolbar toolbar;

    // 定义监听器接口
    public interface ProductManagementListener {
        void onViewProductDetail(Product product);
        void onAddProduct();
        void onEditProduct(Product product);
        void onBackToProductList();
        void onBackToProductDetail(Product product);
    }

    public ProductManagementFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_product_management, container, false);
        
        // 初始化Toolbar
        toolbar = view.findViewById(R.id.toolbar);
        
        // 设置Toolbar的导航图标和点击事件
        toolbar.setNavigationIcon(R.drawable.ic_arrow_back);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 处理返回按钮点击事件
                if (onBackPressed()) {
                    // 如果Fragment处理了返回事件，则不调用父类方法
                    return;
                } else {
                    // 否则返回到主Activity
                    if (getActivity() != null) {
                        getActivity().onBackPressed();
                    }
                }
            }
        });
        
        // 设置默认显示商品主页Fragment
        if (savedInstanceState == null) {
            loadFragment(new ProductHomeFragment());
            updateToolbarTitle("商品管理");
        }
        
        return view;
    }
    
    public void updateToolbarTitle(String title) {
        if (toolbar != null) {
            toolbar.setTitle(title);
        }
    }
    
    public void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getChildFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
    }
    
    public void onViewProductDetail(Product product) {
        ProductDetailFragment fragment = new ProductDetailFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PRODUCT, product);
        fragment.setArguments(args);
        loadFragment(fragment);
        
        // 更新Toolbar标题
        updateToolbarTitle("商品详情");
        // 显示返回按钮
        toolbar.setNavigationIcon(R.drawable.ic_arrow_back);
    }
    
    public void onAddProduct() {
        loadFragment(new ProductAddFragment());
        updateToolbarTitle("添加商品");
        // 显示返回按钮
        toolbar.setNavigationIcon(R.drawable.ic_arrow_back);
    }
    
    public void onEditProduct(Product product) {
        ProductEditFragment fragment = new ProductEditFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PRODUCT, product);
        fragment.setArguments(args);
        loadFragment(fragment);
        updateToolbarTitle("编辑商品");
        // 显示返回按钮
        toolbar.setNavigationIcon(R.drawable.ic_arrow_back);
    }
    
    public void onBackToProductList() {
        loadFragment(new ProductListFragment());
        updateToolbarTitle("商品管理");
        // 显示返回按钮
        toolbar.setNavigationIcon(R.drawable.ic_arrow_back);
    }
    
    public void onBackToProductDetail(Product product) {
        onViewProductDetail(product);
    }
    
    // 处理返回按钮逻辑
    public boolean onBackPressed() {
        // 如果当前显示的是商品主页，则不处理返回事件
        // 否则返回到商品主页
        Fragment currentFragment = getChildFragmentManager().findFragmentById(R.id.fragment_container);
        if (currentFragment instanceof ProductHomeFragment) {
            return false; // 让Activity处理返回事件
        } else {
            loadFragment(new ProductHomeFragment());
            updateToolbarTitle("商品管理");
            // 隐藏返回按钮（主页不需要返回按钮）
            toolbar.setNavigationIcon(null);
            return true; // 消费返回事件
        }
    }
}