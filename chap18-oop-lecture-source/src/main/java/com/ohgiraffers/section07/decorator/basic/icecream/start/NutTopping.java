package com.ohgiraffers.section07.decorator.basic.icecream.start;

public class NutTopping implements Dessert{

    private Dessert inner;

    public NutTopping(Dessert inner) {
        this.inner = inner;
    }

    @Override
    public String name() {
        return inner.name() + " + 견과";
    }

    @Override
    public int price() {
        return inner.price() + 800;
    }
}
