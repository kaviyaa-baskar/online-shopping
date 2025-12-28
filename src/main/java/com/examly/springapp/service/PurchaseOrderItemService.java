package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.PurchaseOrderItem;

public interface PurchaseOrderItemService {
    PurchaseOrderItem createPurchaseOrderItem(PurchaseOrderItem purchaseOrderItem);
    List<PurchaseOrderItem> getPurchaseOrderItemsByOrderId(Long orderId);
}
