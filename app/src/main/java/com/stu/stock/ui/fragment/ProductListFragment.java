package com.stu.stock.ui.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.stu.stock.R;
import com.stu.stock.model.Product;
import com.stu.stock.viewmodel.ProductViewModel;

import java.util.ArrayList;
import java.util.List;

public class ProductListFragment extends Fragment {
    private ProductViewModel productViewModel;
    private ProductAdapter productAdapter;
    private List<Product> productList;
    private List<Product> filteredProductList;
    private TextInputEditText etSearch;
    private MaterialButton btnSearch;

    public ProductListFragment() {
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
        View view = inflater.inflate(R.layout.fragment_product_list, container, false);
        
        // 初始化ViewModel
        productViewModel = new ViewModelProvider(this).get(ProductViewModel.class);
        
        // 初始化UI组件
        initUI(view);
        
        // 初始化RecyclerView
        initRecyclerView(view);
        
        // 设置点击事件
        setClickListeners();
        
        // 设置搜索功能
        setupSearch();
        
        // 观察商品数据变化
        observeProducts();
        
        return view;
    }
    
    private void initUI(View view) {
        etSearch = view.findViewById(R.id.et_search);
        btnSearch = view.findViewById(R.id.btn_search);
    }
    
    private void initRecyclerView(View view) {
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view_products);
        productList = new ArrayList<>();
        filteredProductList = new ArrayList<>();
        productAdapter = new ProductAdapter(filteredProductList, new ProductAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Product product) {
                // 点击商品项，跳转到商品详情
                FragmentActivity activity = getActivity();
                if (activity instanceof ProductManagementFragment.ProductManagementListener) {
                    ((ProductManagementFragment.ProductManagementListener) activity).onViewProductDetail(product);
                }
            }

            @Override
            public void onEditClick(Product product) {
                // 点击编辑按钮，跳转到编辑界面
                FragmentActivity activity = getActivity();
                if (activity instanceof ProductManagementFragment.ProductManagementListener) {
                    ((ProductManagementFragment.ProductManagementListener) activity).onEditProduct(product);
                }
            }

            @Override
            public void onDeleteClick(Product product) {
                // 删除商品
                productViewModel.deleteProduct(product);
                Toast.makeText(getContext(), "商品已删除", Toast.LENGTH_SHORT).show();
            }
        });
        
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(productAdapter);
    }
    
    private void setClickListeners() {
        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performSearch();
            }
        });
    }
    
    private void setupSearch() {
        // 监听输入框文本变化
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // 实时搜索
                filterProducts(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
        
        // 监听软键盘搜索按钮
        etSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    performSearch();
                    return true;
                }
                return false;
            }
        });
    }
    
    private void performSearch() {
        String query = etSearch.getText().toString().trim();
        filterProducts(query);
    }
    
    private void filterProducts(String query) {
        filteredProductList.clear();
        
        if (query.isEmpty()) {
            // 如果搜索框为空，显示所有商品
            filteredProductList.addAll(productList);
        } else {
            // 根据商品名称或编码过滤
            for (Product product : productList) {
                if (product.getName().toLowerCase().contains(query.toLowerCase()) ||
                    product.getCode().toLowerCase().contains(query.toLowerCase())) {
                    filteredProductList.add(product);
                }
            }
        }
        
        productAdapter.notifyDataSetChanged();
    }
    
    private void observeProducts() {
        productViewModel.getAllProducts().observe(getViewLifecycleOwner(), new Observer<List<Product>>() {
            @Override
            public void onChanged(List<Product> products) {
                productList.clear();
                productList.addAll(products);
                
                // 更新过滤后的列表
                String query = etSearch.getText().toString().trim();
                filterProducts(query);
            }
        });
    }
}