package com.ohgiraffers.section07.decorator.basic.icecream.start;

public class ChocoTopping implements Dessert{

    private Dessert inner;

    public ChocoTopping(Dessert inner) {
        this.inner = inner;
    }

    @Override
    public String name() {
        return inner.name() + " + 초코";
    }

    @Override
    public int price() {
        return inner.price() + 1000;
    }
}
