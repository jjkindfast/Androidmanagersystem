package com.stu.stock.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.stu.stock.R;
import com.stu.stock.model.Product;
import com.stu.stock.repository.ProductRepository;
import com.stu.stock.ui.fragment.ProductAdapter;

import java.util.ArrayList;
import java.util.List;

public class InventoryListFragment extends Fragment {

    private Spinner spinnerProducts;
    private Button btnSearch;
    private RecyclerView recyclerViewInventory;
    private ProductAdapter productAdapter;
    private ProductRepository productRepository;
    private List<Product> productList;
    private List<String> productNames;
    private ArrayAdapter<String> spinnerAdapter;

    public InventoryListFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        productRepository = new ProductRepository(requireContext());
        productList = new ArrayList<>();
        productNames = new ArrayList<>();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_inventory_list, container, false);
        
        initViews(view);
        setupRecyclerView();
        loadProducts();
        
        return view;
    }
    
    private void initViews(View view) {
        spinnerProducts = view.findViewById(R.id.spinner_products);
        btnSearch = view.findViewById(R.id.btn_search);
        recyclerViewInventory = view.findViewById(R.id.recycler_view_inventory);
    }
    
    private void setupRecyclerView() {
        productAdapter = new ProductAdapter(productList, new ProductAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Product product) {
                // 处理产品点击事件（如果需要）
            }

            @Override
            public void onEditClick(Product product) {
                // 处理编辑点击事件（如果需要）
            }

            @Override
            public void onDeleteClick(Product product) {
                // 处理删除点击事件（如果需要）
            }
        });
        recyclerViewInventory.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewInventory.setAdapter(productAdapter);
    }
    
    private void loadProducts() {
        productRepository.getAllProducts(new ProductRepository.ProductListCallback() {
            @Override
            public void onProductListReceived(List<Product> products) {
                if (isAdded() && getActivity() != null) {
                    getActivity().runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            productList.clear();
                            productList.addAll(products);
                            
                            productNames.clear();
                            productNames.add("全部商品"); // 添加"全部"选项
                            for (Product product : products) {
                                productNames.add(product.getName());
                            }
                            
                            if (spinnerAdapter == null) {
                                setupSpinner();
                                setupSearchButton();
                            } else {
                                spinnerAdapter.notifyDataSetChanged();
                            }
                            
                            // 默认显示所有商品
                            productAdapter.updateProductList(productList);
                        }
                    });
                }
            }
        });
    }
    
    private void setupSpinner() {
        spinnerAdapter = new ArrayAdapter<>(requireContext(), 
                android.R.layout.simple_spinner_item, productNames);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerProducts.setAdapter(spinnerAdapter);
    }
    
    private void setupSearchButton() {
        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 检查数据是否已加载
                if (productList == null || productList.isEmpty()) {
                    Toast.makeText(getContext(), "商品数据尚未加载完成，请稍后再试", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                int selectedPosition = spinnerProducts.getSelectedItemPosition();
                
                // 检查选中位置是否有效
                if (selectedPosition < 0 || selectedPosition >= productNames.size()) {
                    Toast.makeText(getContext(), "请选择有效的商品", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                if (selectedPosition == 0) {
                    // 显示所有商品
                    productAdapter.updateProductList(productList);
                } else {
                    // 检查索引是否有效
                    int productIndex = selectedPosition - 1;
                    if (productIndex < productList.size()) {
                        // 显示选中的商品
                        Product selectedProduct = productList.get(productIndex);
                        List<Product> filteredList = new ArrayList<>();
                        filteredList.add(selectedProduct);
                        productAdapter.updateProductList(filteredList);
                    } else {
                        Toast.makeText(getContext(), "商品数据不一致，请重新加载", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}