package com.ohgiraffers.section10.strategy.example;

public class VipPoint implements PointPolicy {

    @Override
    public int points(int amount) {
        return amount * 3 / 100;
    }
}