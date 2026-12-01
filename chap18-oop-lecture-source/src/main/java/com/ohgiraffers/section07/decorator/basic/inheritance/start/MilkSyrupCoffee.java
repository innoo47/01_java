package com.ohgiraffers.section07.decorator.basic.inheritance.start;

public class MilkSyrupCoffee extends MilkCoffee {

    @Override
    public String name() {
        return super.name() + " + 시럽";
    }

    @Override
    public int price() {
        return super.price() + 300;
    }
}