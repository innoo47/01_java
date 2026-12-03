package com.ohgiraffers.section10.strategy.basic.sale.start;

/* 전략을 쓰는 쪽(콘텍스트): 할인 계산을 DiscountPolicy 객체에게 맡긴다. 이 파일은 고치지 않는다. */
public class Cart {

    private DiscountPolicy policy;

    public Cart(DiscountPolicy policy) {
        this.policy = policy;
    }

    public void setPolicy(DiscountPolicy policy) {
        this.policy = policy;
    }

    public int pay(int price) {
        return price - policy.discount(price);
    }
}