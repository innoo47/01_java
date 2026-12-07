package com.ohgiraffers.section19.flyweight.basic.orchard.start;

// 이 파일은 고치지 않는다.
public class FruitTreeType {

    private String name;
    private String fruit;

    public FruitTreeType(String name, String fruit) {
        this.name = name;
        this.fruit = fruit;
    }

    public void draw(int x, int y) {
        System.out.println(name + "(" + fruit + " 열림) 위치 " + x + ", " + y);
    }
}