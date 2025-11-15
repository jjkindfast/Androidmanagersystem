package com.stu.stock.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.stu.stock.R;
import com.stu.stock.model.Product;
import com.stu.stock.viewmodel.ProductViewModel;

public class ProductEditFragment extends Fragment {
    private ProductViewModel productViewModel;
    private Product product;
    private TextInputEditText etProductName, etProductCode, etProductSpecification, 
                             etProductUnit, etProductCategory, etProductWarningThreshold;
    private MaterialButton btnUpdateProduct, btnCancel;

    public ProductEditFragment() {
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
        View view = inflater.inflate(R.layout.fragment_product_edit, container, false);
        
        // 初始化UI组件
        initUI(view);
        
        // 填充表单数据
        fillForm();
        
        // 设置点击事件
        setClickListeners();
        
        return view;
    }
    
    private void initUI(View view) {
        etProductName = view.findViewById(R.id.et_product_name);
        etProductCode = view.findViewById(R.id.et_product_code);
        etProductSpecification = view.findViewById(R.id.et_product_specification);
        etProductUnit = view.findViewById(R.id.et_product_unit);
        etProductCategory = view.findViewById(R.id.et_product_category);
        etProductWarningThreshold = view.findViewById(R.id.et_product_warning_threshold);
        btnUpdateProduct = view.findViewById(R.id.btn_update_product);
        btnCancel = view.findViewById(R.id.btn_cancel);
    }
    
    private void fillForm() {
        if (product != null) {
            etProductName.setText(product.getName());
            etProductCode.setText(product.getCode());
            etProductSpecification.setText(product.getSpecification());
            etProductUnit.setText(product.getUnit());
            etProductCategory.setText(product.getCategory());
            etProductWarningThreshold.setText(product.getWarningThreshold() != null ? 
                String.valueOf(product.getWarningThreshold()) : "");
        }
    }
    
    private void setClickListeners() {
        btnUpdateProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateProduct();
            }
        });
        
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 返回到商品列表
                FragmentActivity activity = getActivity();
                if (activity instanceof ProductManagementFragment.ProductManagementListener) {
                    ((ProductManagementFragment.ProductManagementListener) activity).onBackToProductList();
                }
            }
        });
    }
    
    private void updateProduct() {
        if (product == null) {
            Toast.makeText(requireContext(), "商品信息错误", Toast.LENGTH_SHORT).show();
            return;
        }
        
        String name = etProductName.getText().toString().trim();
        String code = etProductCode.getText().toString().trim();
        String specification = etProductSpecification.getText().toString().trim();
        String unit = etProductUnit.getText().toString().trim();
        String category = etProductCategory.getText().toString().trim();
        String warningThresholdStr = etProductWarningThreshold.getText().toString().trim();
        
        if (name.isEmpty() || code.isEmpty()) {
            Toast.makeText(requireContext(), "请填写商品名称和编码", Toast.LENGTH_SHORT).show();
            return;
        }
        
        product.setName(name);
        product.setCode(code);
        product.setSpecification(specification);
        product.setUnit(unit);
        product.setCategory(category);
        
        if (!warningThresholdStr.isEmpty()) {
            try {
                product.setWarningThreshold(Integer.parseInt(warningThresholdStr));
            } catch (NumberFormatException e) {
                Toast.makeText(requireContext(), "请输入有效的预警阈值", Toast.LENGTH_SHORT).show();
                return;
            }
        } else {
            product.setWarningThreshold(null);
        }
        
        productViewModel.updateProduct(product);
        Toast.makeText(requireContext(), "商品已更新", Toast.LENGTH_SHORT).show();
        
        // 返回到商品详情
        FragmentActivity activity = getActivity();
        if (activity instanceof ProductManagementFragment.ProductManagementListener) {
            ((ProductManagementFragment.ProductManagementListener) activity).onBackToProductDetail(product);
        }
    }
}