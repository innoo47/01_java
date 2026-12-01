package com.ohgiraffers.section07.decorator.basic.tea.start;

public class MilkTea implements Tea {

    @Override
    public String name() {
        return "밀크티";
    }

    @Override
    public int price() {
        return 4500;
    }
}