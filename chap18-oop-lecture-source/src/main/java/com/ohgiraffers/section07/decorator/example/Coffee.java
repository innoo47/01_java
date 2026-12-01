package com.ohgiraffers.section07.decorator.example;

public class Coffee implements Drink {

    @Override
    public String name() {
        return "커피";
    }

    @Override
    public int price() {
        return 4000;
    }
}