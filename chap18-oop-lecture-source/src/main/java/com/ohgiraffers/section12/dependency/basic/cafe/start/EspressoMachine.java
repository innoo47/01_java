package com.ohgiraffers.section12.dependency.basic.cafe.start;

public class EspressoMachine implements CoffeeMaker {

    @Override
    public String brew(String menu) {
        return "에스프레소 머신으로 " + menu + " 추출";
    }
}