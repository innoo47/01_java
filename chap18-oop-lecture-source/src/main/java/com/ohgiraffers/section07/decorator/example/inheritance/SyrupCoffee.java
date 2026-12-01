package com.ohgiraffers.section07.decorator.example.inheritance;

public class SyrupCoffee extends Coffee {

    @Override
    public String name() {
        return super.name() + " + 시럽";
    }

    @Override
    public int price() {
        return super.price() + 300;
    }
}