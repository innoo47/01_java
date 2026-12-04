package com.ohgiraffers.section12.dependency.bookstore.complete;

public class Customer {

    private String name;
    private DiscountPolicy discountPolicy;

    public Customer(String name, DiscountPolicy discountPolicy) {
        this.name = name;
        this.discountPolicy = discountPolicy;
    }

    public String getName() {
        return name;
    }

    public DiscountPolicy getDiscountPolicy() {
        return discountPolicy;
    }
}
