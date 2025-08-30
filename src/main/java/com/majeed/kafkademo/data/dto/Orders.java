package com.majeed.kafkademo.data.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Orders {
    @JsonProperty("order_id")
    private int orderId;

    @JsonProperty("product_id")
    private int productId;

    @JsonProperty("status")
    private String status;

    public Orders() {}

    public Orders(int orderId, int productId, String status) {
        this.orderId = orderId;
        this.productId = productId;
        this.status = status;
    }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Orders{" +
                "order_id=" + orderId +
                ", product_id=" + productId +
                ", status='" + status + '\'' +
                '}';
    }
}