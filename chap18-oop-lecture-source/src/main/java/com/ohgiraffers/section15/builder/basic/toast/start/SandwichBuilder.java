package com.ohgiraffers.section15.builder.basic.toast.start;

public class SandwichBuilder {

    private String bread = "화이트";
    private int size = 15;
    private boolean vegetable;
    private String sauce = "없음";
    private boolean toasted;

    public SandwichBuilder bread(String bread) {
        this.bread = bread;
        return this;
    }

    public SandwichBuilder size(int size) {
        this.size = size;
        return this;
    }

    public SandwichBuilder vegetable(boolean vegetable) {
        this.vegetable = vegetable;
        return this;
    }

    public SandwichBuilder sauce(String sauce) {
        this.sauce = sauce;
        return this;
    }

    public SandwichBuilder toasted(boolean toasted) {
        this.toasted = toasted;
        return this;
    }

    public Sandwich build() {
        return new Sandwich(bread, size, vegetable, sauce, toasted);
    }
}