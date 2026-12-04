package com.ohgiraffers.section12.dependency.bookstore.complete;

public class NoDiscount implements DiscountPolicy {

    @Override
    public int discount(int amount) {
        return 0;
    }
}
