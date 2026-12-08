package com.ohgiraffers.section27.templatemethod.basic.kitchen.start;

public class CurryCook extends Cook {

    // TODO 단계 2: Cook을 물려받게 바꾸고, cut()과 heat()를 채운 뒤 이 cook()을 지운다


    @Override
    protected void cut() {
        System.out.println("감자와 당근을 썬다");
    }

    @Override
    protected void heat() {
        System.out.println("카레 가루를 넣고 끓인다");
    }
}