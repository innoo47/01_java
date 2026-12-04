package com.ohgiraffers.section15.builder.basic.toast.start;

/* 샌드위치 주문 하나다. 값을 모두 생성자로 한꺼번에 받는다. */
public class Sandwich {

    private String bread;
    private int size;
    private boolean vegetable;
    private String sauce;
    private boolean toasted;

    public Sandwich(String bread, int size, boolean vegetable, String sauce, boolean toasted) {
        this.bread = bread;
        this.size = size;
        this.vegetable = vegetable;
        this.sauce = sauce;
        this.toasted = toasted;
    }

    public String describe() {
        return bread + " " + size + "cm, 채소: " + vegetable + ", 소스: " + sauce + ", 굽기: " + toasted;
    }
}