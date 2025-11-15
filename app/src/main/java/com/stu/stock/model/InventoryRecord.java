package com.stu.stock.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.Ignore;

import java.io.Serializable;
import java.util.Date;

@Entity(tableName = "inventory_records")
public class InventoryRecord implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private Long id;
    private Long productId;
    private String productName;
    private String productCode;
    private Integer quantity;
    private Double price;
    private String type; // "INBOUND" or "OUTBOUND"
    private Date recordDate;

    // 默认构造函数
    public InventoryRecord() {}

    // 带参数的构造函数
    @Ignore
    public InventoryRecord(Long productId, String productName, String productCode, 
                          Integer quantity, Double price, String type, Date recordDate) {
        this.productId = productId;
        this.productName = productName;
        this.productCode = productCode;
        this.quantity = quantity;
        this.price = price;
        this.type = type;
        this.recordDate = recordDate;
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

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Date getRecordDate() {
        return recordDate;
    }

    public void setRecordDate(Date recordDate) {
        this.recordDate = recordDate;
    }
}