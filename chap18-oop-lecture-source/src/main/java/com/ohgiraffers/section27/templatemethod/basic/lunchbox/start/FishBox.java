package com.ohgiraffers.section27.templatemethod.basic.lunchbox.start;

public class FishBox extends LunchBox {
    @Override
    protected void addSide() {
        System.out.println("생선구이를 담는다");
    }
}
