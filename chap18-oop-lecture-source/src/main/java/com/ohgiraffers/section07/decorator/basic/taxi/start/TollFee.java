package com.ohgiraffers.section07.decorator.basic.taxi.start;

public class TollFee implements Fare {

    private Fare inner;

    public TollFee(Fare inner) {
        this.inner = inner;
    }

    @Override
    public int amount() {
        return inner.amount() + 2000;
    }
}
