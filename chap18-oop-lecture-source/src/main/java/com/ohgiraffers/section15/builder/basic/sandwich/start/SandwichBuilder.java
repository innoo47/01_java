package com.ohgiraffers.section15.builder.basic.sandwich.start;

public class SandwichBuilder {

    // TODO 단계 1: Sandwich와 같은 필드 네 개를 만들고, 맨 아래에 그 값으로 Sandwich를 만들어 돌려주는 build 메소드를 만든다
    private String bread = "화이트";
    private int size = 15;
    private boolean vegetable;
    private String sauce = "없음";

    public SandwichBuilder bread(String bread){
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

    // TODO 단계 2: 필드와 build 사이에 값마다 메소드를 하나씩 만든다. 받은 값을 필드에 넣고 this를 돌려준다
    public Sandwich build() {
        return new Sandwich(bread, size, vegetable, sauce);
    }


}