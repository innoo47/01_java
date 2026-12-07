package com.ohgiraffers.section19.flyweight.example;

public class PlainTree {

    private String name;
    private String color;
    private int x;
    private int y;

    public PlainTree(String name, String color, int x, int y) {
        this.name = name;
        this.color = color;
        this.x = x;
        this.y = y;
    }

    public void draw() {
        System.out.println(name + "(" + color + ") 위치 " + x + ", " + y);
    }
}