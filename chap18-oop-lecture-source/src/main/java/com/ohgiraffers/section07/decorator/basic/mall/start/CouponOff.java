package com.ohgiraffers.section07.decorator.basic.mall.start;

/* 이 클래스는 고치지 않는다. 3000원 쿠폰: 감싼 금액에서 3000원을 뺀다. */
public class CouponOff implements Price {

    private Price inner;

    public CouponOff(Price inner) {
        this.inner = inner;
    }

    @Override
    public int amount() {
        return inner.amount() - 3000;
    }
}