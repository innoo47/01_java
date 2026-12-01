package com.ohgiraffers.section07.decorator.basic.laptop.start;

public class RamLaptop extends Laptop {

    @Override
    public String name() {
        return super.name() + " + 램 추가";
    }

    @Override
    public int price() {
        // TODO 단계 2: 200000을 300000으로 바꾼다
        return super.price() + 300000;
    }
}