package com.ohgiraffers.section07.decorator.example;

/* 우유 추가: 감싼 음료에 이름과 500원을 더한다. */
public class MilkDecorator implements Drink {

    private Drink inner;

    public MilkDecorator(Drink inner) {
        this.inner = inner;
    }

    @Override
    public String name() {
        return inner.name() + " + 우유";
    }

    @Override
    public int price() {
        return inner.price() + 500;
    }
}