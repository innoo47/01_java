package com.ohgiraffers.section15.builder.example;

public class SandwichBuilder {

    private String bread = "화이트";
    private boolean cheese;
    private boolean ham;
    private String sauce = "없음";
    private int quantity = 1;

    public SandwichBuilder bread(String bread) {
        this.bread = bread;
        return this;
    }

    public SandwichBuilder cheese(boolean cheese) {
        this.cheese = cheese;
        return this;
    }

    public SandwichBuilder ham(boolean ham) {
        this.ham = ham;
        return this;
    }

    public SandwichBuilder sauce(String sauce) {
        this.sauce = sauce;
        return this;
    }

    public SandwichBuilder quantity(int quantity) {
        this.quantity = quantity;
        return this;
    }

    public Sandwich build() {
        return new Sandwich(bread, cheese, ham, sauce, quantity);
    }
}