package com.ohgiraffers.section07.decorator.basic.pizza.start;

public class BaconPizza extends Pizza {

    @Override
    public String name() {
        return super.name() + " + 베이컨";
    }

    @Override
    public int price() {
        return super.price() + 3500;
    }
}