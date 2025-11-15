package com.stu.stock.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.google.android.material.card.MaterialCardView;
import com.stu.stock.R;
import com.stu.stock.ui.ProductManagementActivity;

public class ProductHomeFragment extends Fragment {
    
    // 定义接口用于与宿主Activity通信
    public interface OnHomeFragmentInteractionListener {
        void onInboundManagementSelected();
        void onOutboundManagementSelected();
        void onRecordQuerySelected();
        void onStockWarningSelected();
    }
    
    private OnHomeFragmentInteractionListener mListener;

    public ProductHomeFragment() {
        // Required empty public constructor
    }
    
    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnHomeFragmentInteractionListener) {
            mListener = (OnHomeFragmentInteractionListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnHomeFragmentInteractionListener");
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_product_home, container, false);
        
        // 初始化UI组件
        initUI(view);
        
        return view;
    }
    
    private void initUI(View view) {
        MaterialCardView cardProductList = view.findViewById(R.id.card_product_list);
        MaterialCardView cardInbound = view.findViewById(R.id.card_inbound);
        MaterialCardView cardOutbound = view.findViewById(R.id.card_outbound);
        MaterialCardView cardRecordQuery = view.findViewById(R.id.card_record_query);
        MaterialCardView cardStockWarning = view.findViewById(R.id.card_stock_warning);
        
        // 设置点击事件
        cardProductList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 跳转到商品管理Activity
                Intent intent = new Intent(getActivity(), ProductManagementActivity.class);
                startActivity(intent);
            }
        });
        
        cardInbound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 通知宿主Activity切换到入库管理
                if (mListener != null) {
                    mListener.onInboundManagementSelected();
                }
            }
        });
        
        cardOutbound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 通知宿主Activity切换到出库管理
                if (mListener != null) {
                    mListener.onOutboundManagementSelected();
                }
            }
        });
        
        cardRecordQuery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 通知宿主Activity切换到记录查询
                if (mListener != null) {
                    mListener.onRecordQuerySelected();
                }
            }
        });
        
        cardStockWarning.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 通知宿主Activity切换到库存预警
                if (mListener != null) {
                    mListener.onStockWarningSelected();
                }
            }
        });
    }
}