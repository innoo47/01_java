package com.ohgiraffers.section12.dependency.bookstore.complete;

public class VipDiscount implements DiscountPolicy {

    @Override
    public int discount(int amount) {
        return amount * 10 / 100;
    }
}
