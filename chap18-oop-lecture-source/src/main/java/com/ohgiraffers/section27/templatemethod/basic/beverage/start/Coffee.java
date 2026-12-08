package com.ohgiraffers.section27.templatemethod.basic.beverage.start;

public class Coffee extends Drink {

    @Override
    protected void brew() {
        System.out.println("커피 가루에 물을 내린다");
    }

    // TODO 단계 3: addExtra()를 다시 정의해 「설탕을 넣는다」를 출력한다

    @Override
    protected void addExtra() {
        System.out.println("설탕을 넣는다");
    }
}