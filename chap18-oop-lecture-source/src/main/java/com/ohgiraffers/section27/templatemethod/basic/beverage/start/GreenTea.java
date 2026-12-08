package com.ohgiraffers.section27.templatemethod.basic.beverage.start;

/* 녹차는 더할 것이 없다. 이 파일은 고치지 않는다. */
public class GreenTea extends Drink {

    @Override
    protected void brew() {
        System.out.println("녹차 잎을 우린다");
    }
}