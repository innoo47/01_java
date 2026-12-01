package com.ohgiraffers.section07.decorator.bookstore.start;

public class Customer {

    private String name;
    private int discountRate;

    public Customer(String name, int discountRate) {
        this.name = name;
        this.discountRate = discountRate;
    }

    public String getName() {
        return name;
    }

    public int getDiscountRate() {
        return discountRate;
    }
}