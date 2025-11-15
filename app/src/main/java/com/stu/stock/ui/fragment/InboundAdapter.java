package com.stu.stock.ui.fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.stu.stock.R;
import com.stu.stock.model.InventoryRecord;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class InboundAdapter extends RecyclerView.Adapter<InboundAdapter.InboundViewHolder> {
    private List<InventoryRecord> inboundList;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    public InboundAdapter(List<InventoryRecord> inboundList) {
        this.inboundList = inboundList;
    }

    @NonNull
    @Override
    public InboundViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_inbound, parent, false);
        return new InboundViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull InboundViewHolder holder, int position) {
        InventoryRecord record = inboundList.get(position);
        String dateStr = record.getRecordDate() != null ? dateFormat.format(record.getRecordDate()) : "";
        String priceStr = record.getPrice() != null ? String.valueOf(record.getPrice()) : "0.0";
        String recordText = dateStr + " 入库 " + record.getProductName() + 
                          " 数量: " + record.getQuantity() + " 价格: " + priceStr;
        holder.tvRecord.setText(recordText);
    }

    @Override
    public int getItemCount() {
        return inboundList.size();
    }

    static class InboundViewHolder extends RecyclerView.ViewHolder {
        TextView tvRecord;

        public InboundViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRecord = itemView.findViewById(R.id.tv_record);
        }
    }
}