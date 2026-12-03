package com.ohgiraffers.section10.strategy.example;

public class NormalPoint implements PointPolicy {

    @Override
    public int points(int amount) {
        return amount * 1 / 100;
    }
}