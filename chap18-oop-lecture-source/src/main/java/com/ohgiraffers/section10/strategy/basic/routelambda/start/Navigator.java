package com.ohgiraffers.section10.strategy.basic.routelambda.start;

/* 전략을 쓰는 쪽: 예상 시간 계산을 MoveStrategy 객체에게 맡긴다. 이동 수단이 늘어도 이 클래스는 고치지 않는다. */
public class Navigator {

    private MoveStrategy strategy;

    public void setStrategy(MoveStrategy strategy) {
        this.strategy = strategy;
    }

    public int estimate(int km) {
        return strategy.minutes(km);
    }
}