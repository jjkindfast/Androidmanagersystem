package com.stu.stock.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.button.MaterialButton;
import com.stu.stock.R;
import com.stu.stock.model.Product;
import com.stu.stock.viewmodel.ProductViewModel;

public class ProductDetailFragment extends Fragment {
    private ProductViewModel productViewModel;
    private Product product;
    private TextView tvName, tvCode, tvSpecification, tvUnit, tvCategory, 
                    tvStockQuantity, tvWarningThreshold;
    private MaterialButton btnEdit, btnDelete;

    public ProductDetailFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        productViewModel = new ViewModelProvider(this).get(ProductViewModel.class);
        
        // 获取传递的商品数据
        Bundle args = getArguments();
        if (args != null) {
            product = (Product) args.getSerializable("product");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_product_detail, container, false);
        
        // 初始化UI组件
        initUI(view);
        
        // 显示商品信息
        displayProductInfo();
        
        // 设置点击事件
        setClickListeners();
        
        return view;
    }
    
    private void initUI(View view) {
        tvName = view.findViewById(R.id.tv_product_name);
        tvCode = view.findViewById(R.id.tv_product_code);
        tvSpecification = view.findViewById(R.id.tv_product_specification);
        tvUnit = view.findViewById(R.id.tv_product_unit);
        tvCategory = view.findViewById(R.id.tv_product_category);
        tvStockQuantity = view.findViewById(R.id.tv_product_stock_quantity);
        tvWarningThreshold = view.findViewById(R.id.tv_product_warning_threshold);
        btnEdit = view.findViewById(R.id.btn_edit_product);
        btnDelete = view.findViewById(R.id.btn_delete_product);
    }
    
    private void displayProductInfo() {
        if (product != null) {
            tvName.setText(product.getName() != null ? product.getName() : "");
            tvCode.setText(product.getCode() != null ? product.getCode() : "");
            tvSpecification.setText(product.getSpecification() != null ? product.getSpecification() : "");
            tvUnit.setText(product.getUnit() != null ? product.getUnit() : "");
            tvCategory.setText(product.getCategory() != null ? product.getCategory() : "");
            tvStockQuantity.setText(product.getStockQuantity() != null ? 
                String.valueOf(product.getStockQuantity()) : "");
            tvWarningThreshold.setText(product.getWarningThreshold() != null ? 
                String.valueOf(product.getWarningThreshold()) : "");
                
            // 检查库存是否低于预警值，如果是则高亮显示
            if (product.getStockQuantity() != null && product.getWarningThreshold() != null &&
                product.getStockQuantity() < product.getWarningThreshold()) {
                tvStockQuantity.setTextColor(getResources().getColor(R.color.red_500));
            } else {
                tvStockQuantity.setTextColor(getResources().getColor(R.color.black));
            }
        }
    }
    
    private void setClickListeners() {
        btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 跳转到编辑界面
                FragmentActivity activity = getActivity();
                if (activity instanceof ProductManagementFragment.ProductManagementListener) {
                    ((ProductManagementFragment.ProductManagementListener) activity).onEditProduct(product);
                }
            }
        });
        
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 显示确认删除对话框
                if (requireContext() != null) {
                    new AlertDialog.Builder(requireContext())
                        .setTitle("确认删除")
                        .setMessage("确定要删除商品 \"" + product.getName() + "\" 吗？此操作不可撤销。")
                        .setPositiveButton("删除", (dialog, which) -> {
                            // 删除商品
                            productViewModel.deleteProduct(product);
                            
                            // 返回到商品列表
                            FragmentActivity activity = getActivity();
                            if (activity instanceof ProductManagementFragment.ProductManagementListener) {
                                ((ProductManagementFragment.ProductManagementListener) activity).onBackToProductList();
                            }
                        })
                        .setNegativeButton("取消", null)
                        .show();
                }
            }
        });
    }
}