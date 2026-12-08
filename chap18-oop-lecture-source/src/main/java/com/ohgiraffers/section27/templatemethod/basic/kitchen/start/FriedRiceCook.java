package com.ohgiraffers.section27.templatemethod.basic.kitchen.start;

public class FriedRiceCook extends Cook {

    // TODO 단계 3: CurryCook과 같은 방법으로 Cook을 물려받게 바꾼다


    @Override
    protected void cut() {
        System.out.println("김치를 잘게 썬다");
    }

    @Override
    protected void heat() {
        System.out.println("밥을 넣고 볶는다");
    }
}