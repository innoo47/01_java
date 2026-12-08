package com.ohgiraffers.section27.templatemethod.basic.beverage.start;

/* 음료 만드는 순서는 이 클래스가 정한다. 우려내는 단계(brew)는 하위 클래스가 채운다. */
public abstract class Drink {

    public final void make() {
        System.out.println("물을 끓인다");
        brew();
        System.out.println("컵에 따른다");
        // TODO 단계 2: 이 줄 아래에 addExtra()를 부르는 줄을 넣는다
        addExtra();
    }

    protected abstract void brew();

    // TODO 단계 1: 몸체가 비어 있는 protected void addExtra() 메소드를 만든다
    protected void addExtra() {  }
}