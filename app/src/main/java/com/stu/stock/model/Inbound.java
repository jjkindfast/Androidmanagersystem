package com.stu.stock.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.Ignore;

@Entity(tableName = "inbounds")
public class Inbound {
    @PrimaryKey(autoGenerate = true)
    private Long id;
    private Long productId;
    private Long date;
    private String supplier;
    private Integer quantity;
    private Double price;
    private Integer status; // 0-未确认，1-已确认

    // 默认构造函数
    public Inbound() {}

    // 带参数的构造函数
    @Ignore
    public Inbound(Long productId, String supplier, Integer quantity, Double price) {
        this.productId = productId;
        this.date = System.currentTimeMillis();
        this.supplier = supplier;
        this.quantity = quantity;
        this.price = price;
        this.status = 0; // 默认未确认
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getDate() {
        return date;
    }

    public void setDate(Long date) {
        this.date = date;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}