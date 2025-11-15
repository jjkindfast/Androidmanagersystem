package com.stu.stock.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.stu.stock.R;

public class InventoryQueryFragment extends Fragment {

    public InventoryQueryFragment() {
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
        View view = inflater.inflate(R.layout.fragment_inventory_query, container, false);
        
        // 显示库存预警Fragment，替代已移除的库存盘点功能
        if (savedInstanceState == null) {
            loadFragment(new StockWarningFragment());
        }
        
        return view;
    }
    
    private void loadFragment(Fragment fragment) {
        if (isAdded() && getContext() != null) {
            FragmentTransaction transaction = getChildFragmentManager().beginTransaction();
            transaction.replace(R.id.fragment_container, fragment);
            transaction.commit();
        }
    }
}