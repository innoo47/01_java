package com.ohgiraffers.section12.dependency.example;

public class Robot implements Workable {

    @Override
    public void work() {
        System.out.println("로봇: 일한다");
    }
}