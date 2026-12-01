package com.ohgiraffers.section07.decorator.example;

/* 시럽 추가: 감싼 음료에 이름과 300원을 더한다. */
public class SyrupDecorator implements Drink {

    private Drink inner;

    public SyrupDecorator(Drink inner) {
        this.inner = inner;
    }

    @Override
    public String name() {
        return inner.name() + " + 시럽";
    }

    @Override
    public int price() {
        return inner.price() + 300;
    }
}