package com.ohgiraffers.section10.strategy.basic.sale.start;

/* 전략 인터페이스: 결제 금액을 받아 할인 금액을 돌려준다. 이 파일은 그대로 쓴다. */
public interface DiscountPolicy {

    int discount(int price);
}