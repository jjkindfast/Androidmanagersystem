package com.stu.stock.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

import com.stu.stock.model.Inbound;
import com.stu.stock.repository.InboundRepository;

import java.util.List;

public class InboundViewModel extends AndroidViewModel {
    private InboundRepository inboundRepository;

    public InboundViewModel(@NonNull Application application) {
        super(application);
        inboundRepository = new InboundRepository(application);
    }

    public void insertInbound(Inbound inbound) {
        inboundRepository.insertInbound(inbound);
    }

    public void updateInbound(Inbound inbound) {
        inboundRepository.updateInbound(inbound);
    }

    public void deleteInbound(Inbound inbound) {
        inboundRepository.deleteInbound(inbound);
    }

    public Inbound getInboundById(Long id) {
        return inboundRepository.getInboundById(id);
    }

    public List<Inbound> getAllInbounds() {
        return inboundRepository.getAllInbounds();
    }

    public List<Inbound> getInboundsByProductId(Long productId) {
        return inboundRepository.getInboundsByProductId(productId);
    }

    public List<Inbound> getInboundsByStatus(Integer status) {
        return inboundRepository.getInboundsByStatus(status);
    }

    public void confirmInbound(Inbound inbound) {
        inboundRepository.confirmInbound(inbound);
    }
}