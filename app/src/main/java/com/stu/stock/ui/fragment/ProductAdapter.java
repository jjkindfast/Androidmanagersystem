package com.stu.stock.ui.fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.stu.stock.R;
import com.stu.stock.model.Product;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {
    private List<Product> productList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Product product);
        void onEditClick(Product product);
        void onDeleteClick(Product product);
    }

    public ProductAdapter(List<Product> productList, OnItemClickListener listener) {
        this.productList = productList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.bind(product);
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public void updateProducts(List<Product> newProducts) {
        this.productList.clear();
        this.productList.addAll(newProducts);
        notifyDataSetChanged();
    }
    
    public void updateProductList(List<Product> newProducts) {
        updateProducts(newProducts);
    }

    class ProductViewHolder extends RecyclerView.ViewHolder {
        private TextView tvName, tvCode, tvSpecification, tvUnit, tvCategory, 
                        tvStockQuantity, tvWarningThreshold;
        private MaterialButton btnEdit, btnDelete;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_product_name);
            tvCode = itemView.findViewById(R.id.tv_product_code);
            tvSpecification = itemView.findViewById(R.id.tv_product_specification);
            tvUnit = itemView.findViewById(R.id.tv_product_unit);
            tvCategory = itemView.findViewById(R.id.tv_product_category);
            tvStockQuantity = itemView.findViewById(R.id.tv_product_stock_quantity);
            tvWarningThreshold = itemView.findViewById(R.id.tv_product_warning_threshold);
            btnEdit = itemView.findViewById(R.id.btn_edit_product);
            btnDelete = itemView.findViewById(R.id.btn_delete_product);
        }

        public void bind(Product product) {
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
                tvStockQuantity.setTextColor(itemView.getContext().getResources().getColor(R.color.red_500));
            } else {
                tvStockQuantity.setTextColor(itemView.getContext().getResources().getColor(R.color.black));
            }

            // 设置点击事件
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null) {
                        listener.onItemClick(product);
                    }
                }
            });

            btnEdit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null) {
                        listener.onEditClick(product);
                    }
                }
            });

            btnDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // 显示确认对话框
                    if (itemView.getContext() != null) {
                        new AlertDialog.Builder(itemView.getContext())
                            .setTitle("确认删除")
                            .setMessage("确定要删除商品 \"" + product.getName() + "\" 吗？此操作不可撤销。")
                            .setPositiveButton("删除", (dialog, which) -> {
                                if (listener != null) {
                                    listener.onDeleteClick(product);
                                }
                                Toast.makeText(itemView.getContext(), "商品已删除", Toast.LENGTH_SHORT).show();
                            })
                            .setNegativeButton("取消", null)
                            .show();
                    }
                }
            });
        }
    }
}