package com.stu.stock.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.stu.stock.R;
import com.stu.stock.model.InventoryRecord;
import com.stu.stock.model.Product;
import com.stu.stock.viewmodel.InventoryRecordViewModel;
import com.stu.stock.viewmodel.ProductViewModel;

import java.util.ArrayList;
import java.util.List;

public class InventoryRecordFragment extends Fragment {
    private ProductViewModel productViewModel;
    private InventoryRecordViewModel recordViewModel;
    private AutoCompleteTextView actProductSelector;
    private MaterialButton btnQuery;
    private RecyclerView recyclerViewRecords;
    private List<InventoryRecord> recordList;
    private RecordAdapter recordAdapter;
    private List<Product> productList;
    private ArrayAdapter<String> productAdapter;
    private static final String ALL_PRODUCTS = "全部";

    public InventoryRecordFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        productViewModel = new ViewModelProvider(this).get(ProductViewModel.class);
        recordViewModel = new ViewModelProvider(this).get(InventoryRecordViewModel.class);
        productList = new ArrayList<>();
        recordList = new ArrayList<>();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_inventory_record, container, false);
        
        // 初始化UI组件
        initUI(view);
        
        // 初始化商品选择器
        initProductSelector();
        
        // 初始化RecyclerView
        initRecyclerView(view);
        
        // 设置点击事件
        setClickListeners();
        
        // 观察商品数据变化
        observeProducts();
        
        // 观察记录数据变化
        observeRecords();
        
        return view;
    }
    
    private void initUI(View view) {
        actProductSelector = view.findViewById(R.id.act_product_selector);
        btnQuery = view.findViewById(R.id.btn_query);
        recyclerViewRecords = view.findViewById(R.id.recycler_view_records);
    }
    
    private void initProductSelector() {
        List<String> productNames = new ArrayList<>();
        productNames.add(ALL_PRODUCTS); // 添加"全部"选项
        productAdapter = new ArrayAdapter<>(requireContext(), 
            android.R.layout.simple_dropdown_item_1line, productNames);
        actProductSelector.setAdapter(productAdapter);
    }
    
    private void initRecyclerView(View view) {
        recordAdapter = new RecordAdapter(recordList);
        
        recyclerViewRecords.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerViewRecords.setAdapter(recordAdapter);
    }
    
    private void setClickListeners() {
        btnQuery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                queryRecords();
            }
        });
    }
    
    private void observeProducts() {
        productViewModel.getAllProducts().observe(getViewLifecycleOwner(), products -> {
            productList.clear();
            productList.addAll(products);
            
            // 更新商品选择器
            List<String> productNames = new ArrayList<>();
            productNames.add(ALL_PRODUCTS); // 添加"全部"选项
            for (Product product : products) {
                productNames.add(product.getName() + " (" + product.getCode() + ")");
            }
            productAdapter.clear();
            productAdapter.addAll(productNames);
            productAdapter.notifyDataSetChanged();
        });
    }
    
    private void observeRecords() {
        recordViewModel.getAllRecords().observe(getViewLifecycleOwner(), records -> {
            recordList.clear();
            recordList.addAll(records);
            recordAdapter.notifyDataSetChanged();
        });
    }
    
    private void queryRecords() {
        String selectedProduct = actProductSelector.getText().toString().trim();
        
        // 如果选择"全部"或未选择商品，则显示所有记录
        if (selectedProduct.isEmpty() || selectedProduct.equals(ALL_PRODUCTS)) {
            recordViewModel.loadAllRecords();
        } else {
            // 查找选中的商品
            Product product = findProductByNameOrCode(selectedProduct);
            if (product != null) {
                // 查询特定商品的记录
                recordViewModel.getRecordsByProductId(product.getId());
            } else {
                recordViewModel.loadAllRecords();
            }
        }
    }
    
    private Product findProductByNameOrCode(String productText) {
        // 从productText中提取商品名称或编码
        // 格式为 "商品名称 (编码)"
        String productName = productText;
        String productCode = "";
        
        int startIndex = productText.indexOf('(');
        int endIndex = productText.indexOf(')');
        if (startIndex != -1 && endIndex != -1 && endIndex > startIndex) {
            productName = productText.substring(0, startIndex).trim();
            productCode = productText.substring(startIndex + 1, endIndex);
        }
        
        // 查找匹配的商品
        for (Product product : productList) {
            if (product.getName().equals(productName) || 
                (product.getCode() != null && product.getCode().equals(productCode))) {
                return product;
            }
        }
        
        return null;
    }
}