package com.ohgiraffers.section27.templatemethod.basic.lunchbox.start;

public class BulgogiBox extends LunchBox {

    @Override
    protected void addSide() {
        System.out.println("불고기를 담는다");
    }
}