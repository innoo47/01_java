package com.ohgiraffers.section12.dependency.basic.cafe.start;

public class HandDrip implements CoffeeMaker {

    @Override
    public String brew(String menu) {
        return "핸드드립으로 " + menu + " 추출";
    }
}