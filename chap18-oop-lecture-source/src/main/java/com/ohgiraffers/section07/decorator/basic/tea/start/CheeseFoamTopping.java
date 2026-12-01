package com.ohgiraffers.section07.decorator.basic.tea.start;

public class CheeseFoamTopping implements Tea {

    private Tea inner;

    public CheeseFoamTopping(Tea inner) {
        this.inner = inner;
    }

    @Override
    public String name() {
        return inner.name() + " + 치즈폼";
    }

    @Override
    public int price() {
        return inner.price() + 1000;
    }
}
