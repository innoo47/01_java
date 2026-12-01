package com.ohgiraffers.section07.decorator.example;

/* 정률 할인: 감싼 음료의 금액에서 10%를 뺀다. */
public class DiscountDecorator implements Drink {

    private Drink inner;

    public DiscountDecorator(Drink inner) {
        this.inner = inner;
    }

    @Override
    public String name() {
        return inner.name() + " + 10% 할인";
    }

    @Override
    public int price() {
        return inner.price() * 90 / 100;
    }
}