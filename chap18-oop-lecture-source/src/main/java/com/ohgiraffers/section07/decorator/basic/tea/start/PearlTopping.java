package com.ohgiraffers.section07.decorator.basic.tea.start;

/* 이 클래스는 고치지 않는다. 감싼 음료에 펄과 500원을 더한다. */
public class PearlTopping implements Tea {

    private Tea inner;

    public PearlTopping(Tea inner) {
        this.inner = inner;
    }

    @Override
    public String name() {
        return inner.name() + " + 펄";
    }

    @Override
    public int price() {
        return inner.price() + 500;
    }
}