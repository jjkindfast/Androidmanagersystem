package com.stu.stock.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.stu.stock.R;
import com.stu.stock.model.InventoryRecord;
import com.stu.stock.model.Product;
import com.stu.stock.viewmodel.InventoryRecordViewModel;
import com.stu.stock.viewmodel.ProductViewModel;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OutboundManagementFragment extends Fragment {
    private ProductViewModel productViewModel;
    private InventoryRecordViewModel recordViewModel;
    private AutoCompleteTextView actProductSelector;
    private TextInputEditText etQuantity, etPrice;
    private MaterialButton btnAddOutbound;
    private RecyclerView recyclerViewOutbounds;
    private List<InventoryRecord> outboundList;
    private OutboundAdapter outboundAdapter;
    private List<Product> productList;
    private ArrayAdapter<String> productAdapter;

    public OutboundManagementFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        productViewModel = new ViewModelProvider(this).get(ProductViewModel.class);
        recordViewModel = new ViewModelProvider(this).get(InventoryRecordViewModel.class);
        productList = new ArrayList<>();
        outboundList = new ArrayList<>();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_outbound_management, container, false);
        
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
        etQuantity = view.findViewById(R.id.et_quantity);
        etPrice = view.findViewById(R.id.et_price);
        btnAddOutbound = view.findViewById(R.id.btn_add_outbound);
        recyclerViewOutbounds = view.findViewById(R.id.recycler_view_outbounds);
    }
    
    private void initProductSelector() {
        List<String> productNames = new ArrayList<>();
        productAdapter = new ArrayAdapter<>(requireContext(), 
            android.R.layout.simple_dropdown_item_1line, productNames);
        actProductSelector.setAdapter(productAdapter);
    }
    
    private void initRecyclerView(View view) {
        outboundAdapter = new OutboundAdapter(outboundList);
        
        recyclerViewOutbounds.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerViewOutbounds.setAdapter(outboundAdapter);
    }
    
    private void setClickListeners() {
        btnAddOutbound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addOutboundRecord();
            }
        });
    }
    
    private void observeProducts() {
        productViewModel.getAllProducts().observe(getViewLifecycleOwner(), products -> {
            productList.clear();
            productList.addAll(products);
            
            // 更新商品选择器
            List<String> productNames = new ArrayList<>();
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
            outboundList.clear();
            // 只显示出库记录
            for (InventoryRecord record : records) {
                if ("OUTBOUND".equals(record.getType())) {
                    outboundList.add(record);
                }
            }
            outboundAdapter.notifyDataSetChanged();
        });
    }
    
    private void addOutboundRecord() {
        String selectedProduct = actProductSelector.getText().toString().trim();
        String quantityStr = etQuantity.getText().toString().trim();
        String priceStr = etPrice.getText().toString().trim();
        
        if (selectedProduct.isEmpty() || quantityStr.isEmpty()) {
            Toast.makeText(getContext(), "请选择商品并填写数量", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // 查找选中的商品
        Product product = findProductByNameOrCode(selectedProduct);
        if (product == null) {
            Toast.makeText(getContext(), "未找到选中的商品", Toast.LENGTH_SHORT).show();
            return;
        }
        
        try {
            int quantity = Integer.parseInt(quantityStr);
            double price = priceStr.isEmpty() ? 0.0 : Double.parseDouble(priceStr);
            
            // 检查库存是否足够
            Integer currentStock = product.getStockQuantity();
            if (currentStock == null) {
                currentStock = 0;
            }
            
            if (currentStock < quantity) {
                Toast.makeText(getContext(), "库存不足，当前库存: " + currentStock, Toast.LENGTH_SHORT).show();
                return;
            }
            
            // 创建出库记录
            InventoryRecord record = new InventoryRecord();
            record.setProductId(product.getId());
            record.setProductName(product.getName());
            record.setProductCode(product.getCode());
            record.setQuantity(quantity);
            record.setPrice(price);
            record.setType("OUTBOUND");
            record.setRecordDate(new Date());
            
            // 保存记录到数据库
            recordViewModel.insertRecord(record);
            
            // 更新商品库存
            product.setStockQuantity(currentStock - quantity);
            productViewModel.updateProduct(product);
            
            // 清空输入框
            actProductSelector.setText("");
            etQuantity.setText("");
            etPrice.setText("");
            
            Toast.makeText(getContext(), "出库记录添加成功", Toast.LENGTH_SHORT).show();
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "请输入有效的数量和价格", Toast.LENGTH_SHORT).show();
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