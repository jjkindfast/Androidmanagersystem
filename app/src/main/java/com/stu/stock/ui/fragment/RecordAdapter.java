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

public class RecordAdapter extends RecyclerView.Adapter<RecordAdapter.RecordViewHolder> {
    private List<InventoryRecord> recordList;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    public RecordAdapter(List<InventoryRecord> recordList) {
        this.recordList = recordList;
    }

    @NonNull
    @Override
    public RecordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_record, parent, false);
        return new RecordViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecordViewHolder holder, int position) {
        InventoryRecord record = recordList.get(position);
        String dateStr = record.getRecordDate() != null ? dateFormat.format(record.getRecordDate()) : "";
        String typeStr = "INBOUND".equals(record.getType()) ? "入库" : "出库";
        String priceStr = record.getPrice() != null ? String.valueOf(record.getPrice()) : "0.0";
        String recordText = dateStr + " " + typeStr + " " + record.getProductName() + 
                          " 数量: " + record.getQuantity() + " 价格: " + priceStr;
        holder.tvRecord.setText(recordText);
    }

    @Override
    public int getItemCount() {
        return recordList.size();
    }

    static class RecordViewHolder extends RecyclerView.ViewHolder {
        TextView tvRecord;

        public RecordViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRecord = itemView.findViewById(R.id.tv_record);
        }
    }
}