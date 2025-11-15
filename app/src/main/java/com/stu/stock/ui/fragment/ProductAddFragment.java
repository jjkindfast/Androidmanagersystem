package com.stu.stock.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.stu.stock.R;
import com.stu.stock.model.Product;
import com.stu.stock.repository.ProductRepository;
import com.stu.stock.ui.AddProductActivity;
import com.stu.stock.viewmodel.ProductViewModel;

public class ProductAddFragment extends Fragment {
    private ProductViewModel productViewModel;
    private TextInputEditText etProductName, etProductCode, etProductSpecification, 
                             etProductUnit, etProductCategory, etProductWarningThreshold;
    private MaterialButton btnAddProduct, btnCancel;
    private MaterialToolbar toolbar;

    public ProductAddFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        productViewModel = new ViewModelProvider(this).get(ProductViewModel.class);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_product_add, container, false);
        
        // 初始化UI组件
        initUI(view);
        
        // 设置点击事件
        setClickListeners();
        
        // 设置Toolbar导航
        setupToolbar();
        
        return view;
    }
    
    private void initUI(View view) {
        toolbar = view.findViewById(R.id.toolbar);
        etProductName = view.findViewById(R.id.et_product_name);
        etProductCode = view.findViewById(R.id.et_product_code);
        etProductSpecification = view.findViewById(R.id.et_product_specification);
        etProductUnit = view.findViewById(R.id.et_product_unit);
        etProductCategory = view.findViewById(R.id.et_product_category);
        etProductWarningThreshold = view.findViewById(R.id.et_product_warning_threshold);
        btnAddProduct = view.findViewById(R.id.btn_add_product);
        btnCancel = view.findViewById(R.id.btn_cancel);
    }
    
    private void setupToolbar() {
        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // 返回到商品列表
                    navigateBackToProductList();
                }
            });
        }
    }
    
    private void setClickListeners() {
        btnAddProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addProduct();
            }
        });
        
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 返回到商品列表
                navigateBackToProductList();
            }
        });
    }
    
    private void addProduct() {
        String name = etProductName.getText().toString().trim();
        String code = etProductCode.getText().toString().trim();
        String specification = etProductSpecification.getText().toString().trim();
        String unit = etProductUnit.getText().toString().trim();
        String category = etProductCategory.getText().toString().trim();
        String warningThresholdStr = etProductWarningThreshold.getText().toString().trim();
        
        if (name.isEmpty() || code.isEmpty()) {
            Toast.makeText(getContext(), "请填写商品名称和编码", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // 检查商品编码是否已存在
        productViewModel.checkProductCodeExists(code, new ProductRepository.ProductCallback() {
            @Override
            public void onProductInserted(long id) {}

            @Override
            public void onProductUpdated(int result) {}

            @Override
            public void onProductDeleted(int result) {}

            @Override
            public void onProductReceived(Product existingProduct) {
                // 在主线程中处理结果
                if (getActivity() != null) {
                    getActivity().runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (existingProduct != null) {
                                // 商品编码已存在
                                Toast.makeText(getContext(), "商品编码已存在，请使用其他编码", Toast.LENGTH_SHORT).show();
                            } else {
                                // 商品编码不存在，可以添加
                                performAddProduct(name, code, specification, unit, category, warningThresholdStr);
                            }
                        }
                    });
                }
            }
        });
    }
    
    private void performAddProduct(String name, String code, String specification, String unit, 
                                  String category, String warningThresholdStr) {
        Product product = new Product();
        product.setName(name);
        product.setCode(code);
        product.setSpecification(specification);
        product.setUnit(unit);
        product.setCategory(category);
        
        if (!warningThresholdStr.isEmpty()) {
            try {
                product.setWarningThreshold(Integer.parseInt(warningThresholdStr));
            } catch (NumberFormatException e) {
                Toast.makeText(getContext(), "请输入有效的预警阈值", Toast.LENGTH_SHORT).show();
                return;
            }
        }
        
        // 设置默认库存数量为0
        product.setStockQuantity(0);
        
        productViewModel.insertProduct(product, new ProductRepository.ProductCallback() {
            @Override
            public void onProductInserted(long id) {
                // 在主线程显示提示并返回
                if (getActivity() != null) {
                    getActivity().runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(getContext(), "商品已添加", Toast.LENGTH_SHORT).show();
                            navigateBackToProductList();
                        }
                    });
                }
            }

            @Override
            public void onProductUpdated(int result) {}

            @Override
            public void onProductDeleted(int result) {}

            @Override
            public void onProductReceived(Product product) {}
        });
    }
    
    private void navigateBackToProductList() {
        // 首先尝试通过ProductManagementListener接口返回
        FragmentActivity activity = getActivity();
        if (activity instanceof ProductManagementFragment.ProductManagementListener) {
            ((ProductManagementFragment.ProductManagementListener) activity).onBackToProductList();
        } else {
            // 如果当前是在AddProductActivity中，直接结束Activity
            if (activity instanceof AddProductActivity) {
                // 在AddProductActivity中，我们需要通知ProductManagementActivity刷新列表
                // 通过设置结果来实现
                activity.setResult(android.app.Activity.RESULT_OK);
                activity.finish();
            } else {
                // 如果当前是在ProductManagementActivity中，直接弹出Fragment
                if (getFragmentManager() != null) {
                    getFragmentManager().popBackStack();
                } else if (getParentFragmentManager() != null) {
                    getParentFragmentManager().popBackStack();
                }
            }
        }
    }
}