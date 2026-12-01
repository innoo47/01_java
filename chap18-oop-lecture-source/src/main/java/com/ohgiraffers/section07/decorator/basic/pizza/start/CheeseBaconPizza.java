package com.ohgiraffers.section07.decorator.basic.pizza.start;

public class CheeseBaconPizza extends CheesePizza {

    @Override
    public String name() {
        return super.name() + " + 베이컨";
    }

    @Override
    public int price() {
        return super.price() + 3500;
    }
}