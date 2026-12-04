package com.ohgiraffers.section11.solid.example;

/* 펭귄도 새라서 Bird를 상속했지만 날 수 없다. 상위 클래스 자리에 넣으면 다르게 동작한다. */
public class Penguin extends Bird {

    @Override
    public String name() {
        return "펭귄";
    }

    @Override
    public String fly() {
        throw new UnsupportedOperationException("펭귄은 날 수 없다");
    }
}