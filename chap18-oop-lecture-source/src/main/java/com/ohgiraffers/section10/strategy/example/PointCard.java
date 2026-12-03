package com.ohgiraffers.section10.strategy.example;

/* 전략을 쓰는 쪽: 적립 계산을 PointPolicy 객체에게 맡기고, 실행 중에 setPolicy로 바꿔 끼울 수 있다. */
public class PointCard {

    private PointPolicy policy;

    public PointCard(PointPolicy policy) {
        this.policy = policy;
    }

    public void setPolicy(PointPolicy policy) {
        this.policy = policy;
    }

    public int earn(int amount) {
        return policy.points(amount);
    }
}