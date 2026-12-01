package com.ohgiraffers.section07.decorator.basic.tea.start;

/* 이 클래스는 고치지 않는다. 감싼 음료에 젤리와 700원을 더한다. */
public class JellyTopping implements Tea {

    private Tea inner;

    public JellyTopping(Tea inner) {
        this.inner = inner;
    }

    @Override
    public String name() {
        return inner.name() + " + 젤리";
    }

    @Override
    public int price() {
        return inner.price() + 700;
    }
}