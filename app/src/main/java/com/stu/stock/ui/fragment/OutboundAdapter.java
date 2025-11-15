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

public class OutboundAdapter extends RecyclerView.Adapter<OutboundAdapter.OutboundViewHolder> {
    private List<InventoryRecord> outboundList;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    public OutboundAdapter(List<InventoryRecord> outboundList) {
        this.outboundList = outboundList;
    }

    @NonNull
    @Override
    public OutboundViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_outbound, parent, false);
        return new OutboundViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OutboundViewHolder holder, int position) {
        InventoryRecord record = outboundList.get(position);
        String dateStr = record.getRecordDate() != null ? dateFormat.format(record.getRecordDate()) : "";
        String priceStr = record.getPrice() != null ? String.valueOf(record.getPrice()) : "0.0";
        String recordText = dateStr + " 出库 " + record.getProductName() + 
                          " 数量: " + record.getQuantity() + " 价格: " + priceStr;
        holder.tvRecord.setText(recordText);
    }

    @Override
    public int getItemCount() {
        return outboundList.size();
    }

    static class OutboundViewHolder extends RecyclerView.ViewHolder {
        TextView tvRecord;

        public OutboundViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRecord = itemView.findViewById(R.id.tv_record);
        }
    }
}