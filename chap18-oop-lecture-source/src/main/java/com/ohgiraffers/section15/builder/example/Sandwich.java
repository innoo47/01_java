package com.ohgiraffers.section15.builder.example;

public class Sandwich {

    private String bread;
    private boolean cheese;
    private boolean ham;
    private String sauce;
    private int quantity;

    public Sandwich(String bread, boolean cheese, boolean ham, String sauce, int quantity) {
        this.bread = bread;
        this.cheese = cheese;
        this.ham = ham;
        this.sauce = sauce;
        this.quantity = quantity;
    }

    public String describe() {
        return "빵: " + bread + ", 치즈: " + cheese + ", 햄: " + ham + ", 소스: " + sauce + ", 수량: " + quantity;
    }
}