package com.ohgiraffers.section07.decorator.basic.inheritance.start;

public class MilkCoffee extends Coffee {

    @Override
    public String name() {
        return super.name() + " + 우유";
    }

    @Override
    public int price() {
        return super.price() + 500;
    }
}