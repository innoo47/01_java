package com.ohgiraffers.section07.decorator.example;

/* 정액 쿠폰: 감싼 음료의 금액에서 1000원을 뺀다. */
public class CouponDecorator implements Drink {

    private Drink inner;

    public CouponDecorator(Drink inner) {
        this.inner = inner;
    }

    @Override
    public String name() {
        return inner.name() + " + 1000원 쿠폰";
    }

    @Override
    public int price() {
        return inner.price() - 1000;
    }
}