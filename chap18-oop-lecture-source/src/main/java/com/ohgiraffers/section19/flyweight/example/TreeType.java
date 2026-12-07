package com.ohgiraffers.section19.flyweight.example;

public class TreeType {

    private String name;
    private String color;

    public TreeType(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public void draw(int x, int y) {
        System.out.println(name + "(" + color + ") 위치 " + x + ", " + y);
    }
}