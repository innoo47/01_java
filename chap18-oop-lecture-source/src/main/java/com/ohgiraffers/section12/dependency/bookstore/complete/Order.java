package com.ohgiraffers.section12.dependency.bookstore.complete;

public class Order {

    private Customer customer;
    private Product product;
    private int quantity;
    private int price;
    private String orderNumber;

    public Order(Customer customer, Product product, int quantity) {
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
    }

    public int amount() {
        return product.getPrice() * quantity;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }
}
