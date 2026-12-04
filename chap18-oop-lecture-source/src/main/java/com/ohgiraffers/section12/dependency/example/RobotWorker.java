package com.ohgiraffers.section12.dependency.example;

/* 로봇은 밥을 먹지 않지만 Worker를 구현하려면 eat()을 만들어야 한다. */
public class RobotWorker implements Worker {

    @Override
    public void work() {
        System.out.println("로봇: 일한다");
    }

    @Override
    public void eat() {
        throw new UnsupportedOperationException("로봇은 먹지 않는다");
    }
}