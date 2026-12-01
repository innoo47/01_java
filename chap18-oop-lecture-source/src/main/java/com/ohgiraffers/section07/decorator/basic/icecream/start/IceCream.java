package com.ohgiraffers.section07.decorator.basic.icecream.start;

public class IceCream implements Dessert {

    @Override
    public String name() {
        return "아이스크림";
    }

    @Override
    public int price() {
        return 3000;
    }
}