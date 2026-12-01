package com.ohgiraffers.section07.decorator.basic.salary.start;

/* 이 클래스는 고치지 않는다. 기본급 3000000원이다. */
public class BasePay implements Pay {

    @Override
    public int amount() {
        return 3000000;
    }
}