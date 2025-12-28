package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

@Entity
public class PurchaseOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long purchaseOrderId;

    private String orderNumber;
    private String orderDate;
    private String status;
    
    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;
   
   
   
    public PurchaseOrder() {
    }

    public PurchaseOrder(Long purchaseOrderId, String orderNumber, String orderDate, String status, Supplier supplier) {
        this.purchaseOrderId = purchaseOrderId;
        this.orderNumber = orderNumber;
        this.orderDate = orderDate;
        this.status = status;
        this.supplier = supplier;
    }



    public Long getPurchaseOrderId() {
        return purchaseOrderId;
    }



    public void setPurchaseOrderId(Long purchaseOrderId) {
        this.purchaseOrderId = purchaseOrderId;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }



    public String getOrderDate() {
        return orderDate;
    }



    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }



    public String getStatus() {
        return status;
    }



    public void setStatus(String status) {
        this.status = status;
    }
    
    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
    

    
    

    
    
}
