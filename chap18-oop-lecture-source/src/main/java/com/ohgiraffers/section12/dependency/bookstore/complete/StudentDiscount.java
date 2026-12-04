package com.ohgiraffers.section12.dependency.bookstore.complete;

public class StudentDiscount implements DiscountPolicy {

    @Override
    public int discount(int amount) {
        return amount * 15 / 100;
    }
}