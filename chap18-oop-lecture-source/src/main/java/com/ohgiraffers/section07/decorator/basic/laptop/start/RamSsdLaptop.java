package com.ohgiraffers.section07.decorator.basic.laptop.start;

public class RamSsdLaptop extends RamLaptop {

    @Override
    public String name() {
        return super.name() + " + SSD 추가";
    }

    @Override
    public int price() {
        return super.price() + 150000;
    }
}