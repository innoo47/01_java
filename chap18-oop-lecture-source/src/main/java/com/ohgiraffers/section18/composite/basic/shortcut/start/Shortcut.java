package com.ohgiraffers.section18.composite.basic.shortcut.start;

// TODO 단계 1: Item을 구현한다고 적고, 이름 name 필드와 이름을 받는 생성자, 1을 돌려주는 size를 만든다
public class Shortcut implements Item {

    private String name;

    public Shortcut(String name) {
        this.name = name;
    }

    @Override
    public int size() {
        return 1;
    }
}