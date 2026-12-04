package com.ohgiraffers.section12.dependency.example;

public class Human implements Workable, Eatable {

    @Override
    public void work() {
        System.out.println("사람: 일한다");
    }

    @Override
    public void eat() {
        System.out.println("사람: 밥 먹는다");
    }
}