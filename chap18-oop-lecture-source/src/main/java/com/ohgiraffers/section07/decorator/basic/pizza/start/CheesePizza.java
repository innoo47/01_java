package com.ohgiraffers.section07.decorator.basic.pizza.start;

public class CheesePizza extends Pizza {

    @Override
    public String name() {
        return super.name() + " + 치즈";
    }

    @Override
    public int price() {
        return super.price() + 2000;
    }
}