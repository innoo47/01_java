package com.ohgiraffers.section07.decorator.basic.taxi.start;

public class NightSurcharge implements Fare {

    private Fare inner;

    public NightSurcharge(Fare inner) {
        this.inner = inner;
    }

    @Override
    public int amount() {
        return inner.amount() * 120 / 100;
    }
}
