package com.ohgiraffers.section10.strategy.basic.sale.start;

/* 할인 없음. 이 파일은 고치지 않는다. */
public class NoDiscount implements DiscountPolicy {

    @Override
    public int discount(int price) {
        return 0;
    }
}