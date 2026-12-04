package com.ohgiraffers.section12.dependency.basic.cafe.start;

/* 바리스타가 쓸 추출 도구를 안에서 직접 만든다. */
public class Barista {

    private CoffeeMaker maker;

    // TODO 단계 4: 이제 쓰지 않는 이 기본 생성자를 지운다

    // TODO 단계 1: CoffeeMaker를 받아 maker에 넣는 생성자 Barista(CoffeeMaker maker)를 더 만든다


    public Barista(CoffeeMaker maker) {
        this.maker = maker;
    }

    public String make(String menu) {
        return maker.brew(menu);
    }
}