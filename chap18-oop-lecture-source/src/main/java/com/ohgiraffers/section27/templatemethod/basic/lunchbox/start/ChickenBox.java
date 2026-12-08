package com.ohgiraffers.section27.templatemethod.basic.lunchbox.start;

public class ChickenBox extends LunchBox {

    @Override
    protected void addSide() {
        System.out.println("닭강정을 담는다");
    }
}