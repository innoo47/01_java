package com.ohgiraffers.section07.decorator.basic.mall.start;

/* 이 클래스는 고치지 않는다. 배송비: 감싼 금액에 2500원을 더한다. */
public class ShippingFee implements Price {

    private Price inner;

    public ShippingFee(Price inner) {
        this.inner = inner;
    }

    @Override
    public int amount() {
        return inner.amount() + 2500;
    }
}