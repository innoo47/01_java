package com.ohgiraffers.section09.facade.bookstore.start;

public class Order {

    private Customer customer;
    private int price;
    private int shippingFee = 3000;
    private String orderNumber;

    public Order(Customer customer, Book book, int quantity) {
        this.customer = customer;
        int amount = book.getPrice() * quantity;
        int afterDiscount = amount - amount * customer.getDiscountRate() / 100;
        if (afterDiscount >= 30000) {
            shippingFee = 0;
        }
        price = afterDiscount + shippingFee;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getPrice() {
        return price;
    }

    public int getShippingFee() {
        return shippingFee;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }
}