package com.ohgiraffers.section07.decorator.basic.mall.start;

/* 이 클래스는 고치지 않는다. 10% 할인: 감싼 금액에서 10%를 뺀다. */
public class PercentOff implements Price {

    private Price inner;

    public PercentOff(Price inner) {
        this.inner = inner;
    }

    @Override
    public int amount() {
        return inner.amount() * 90 / 100;
    }
}