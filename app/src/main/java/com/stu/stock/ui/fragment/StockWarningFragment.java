package com.stu.stock.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.stu.stock.R;
import com.stu.stock.model.Product;
import com.stu.stock.viewmodel.ProductViewModel;

import java.util.ArrayList;
import java.util.List;

public class StockWarningFragment extends Fragment {
    private RecyclerView recyclerView;
    private ProductAdapter productAdapter;
    private ProductViewModel productViewModel;
    private TextView emptyView;

    public StockWarningFragment() {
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
        View view = inflater.inflate(R.layout.fragment_stock_warning, container, false);
        
        // 初始化视图组件
        initViews(view);
        
        // 初始化ViewModel
        productViewModel = new ViewModelProvider(this).get(ProductViewModel.class);
        
        // 设置RecyclerView
        setupRecyclerView();
        
        // 观察商品数据变化
        observeProducts();
        
        return view;
    }
    
    private void initViews(View view) {
        recyclerView = view.findViewById(R.id.recycler_view);
        emptyView = view.findViewById(R.id.empty_view);
    }
    
    private void setupRecyclerView() {
        productAdapter = new ProductAdapter(new ArrayList<>(), new ProductAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Product product) {
                // 点击商品项的处理逻辑
                if (getActivity() instanceof ProductManagementFragment.ProductManagementListener) {
                    ((ProductManagementFragment.ProductManagementListener) getActivity()).onViewProductDetail(product);
                }
            }

            @Override
            public void onEditClick(Product product) {
                // 编辑商品
                if (getActivity() instanceof ProductManagementFragment.ProductManagementListener) {
                    ((ProductManagementFragment.ProductManagementListener) getActivity()).onEditProduct(product);
                }
            }

            @Override
            public void onDeleteClick(Product product) {
                // 删除商品
                productViewModel.deleteProduct(product);
            }
        });
        
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(productAdapter);
    }
    
    private void observeProducts() {
        productViewModel.getAllProducts().observe(getViewLifecycleOwner(), new Observer<List<Product>>() {
            @Override
            public void onChanged(List<Product> products) {
                if (products != null) {
                    // 筛选出低于预警值的商品
                    List<Product> lowStockProducts = new ArrayList<>();
                    for (Product product : products) {
                        if (product.getStockQuantity() != null && product.getWarningThreshold() != null &&
                            product.getStockQuantity() < product.getWarningThreshold()) {
                            lowStockProducts.add(product);
                        }
                    }
                    
                    // 更新适配器数据
                    productAdapter.updateProducts(lowStockProducts);
                    
                    // 根据数据是否为空显示相应视图
                    if (lowStockProducts.isEmpty()) {
                        emptyView.setVisibility(View.VISIBLE);
                        recyclerView.setVisibility(View.GONE);
                    } else {
                        emptyView.setVisibility(View.GONE);
                        recyclerView.setVisibility(View.VISIBLE);
                    }
                }
            }
        });
    }
}