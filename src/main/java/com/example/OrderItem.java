package com.example;

/** 订单行项目。 */
public class OrderItem {

    private String sku;
    private double price;
    private int quantity;

    public OrderItem(String sku, double price, int quantity) {
        this.sku = sku;
        this.price = price;
        this.quantity = quantity;
    }

    public String getSku() {
        return sku;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /** 这一行的金额。 */
    public double subtotal() {
        return price * quantity;
    }
}
