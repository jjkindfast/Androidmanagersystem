package com.stu.stock.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

import com.stu.stock.model.Outbound;
import com.stu.stock.repository.OutboundRepository;

import java.util.List;

public class OutboundViewModel extends AndroidViewModel {
    private OutboundRepository outboundRepository;

    public OutboundViewModel(@NonNull Application application) {
        super(application);
        outboundRepository = new OutboundRepository(application);
    }

    public void insertOutbound(Outbound outbound) {
        outboundRepository.insertOutbound(outbound);
    }

    public void updateOutbound(Outbound outbound) {
        outboundRepository.updateOutbound(outbound);
    }

    public void deleteOutbound(Outbound outbound) {
        outboundRepository.deleteOutbound(outbound);
    }

    public Outbound getOutboundById(Long id) {
        return outboundRepository.getOutboundById(id);
    }

    public List<Outbound> getAllOutbounds() {
        return outboundRepository.getAllOutbounds();
    }

    public List<Outbound> getOutboundsByProductId(Long productId) {
        return outboundRepository.getOutboundsByProductId(productId);
    }

    public List<Outbound> getOutboundsByStatus(Integer status) {
        return outboundRepository.getOutboundsByStatus(status);
    }

    public boolean confirmOutbound(Outbound outbound) {
        return outboundRepository.confirmOutbound(outbound);
    }

    public double calculateProfit(Outbound outbound) {
        return outboundRepository.calculateProfit(outbound);
    }
}