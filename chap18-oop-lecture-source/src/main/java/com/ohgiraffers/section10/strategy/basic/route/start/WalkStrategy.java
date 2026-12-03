package com.ohgiraffers.section10.strategy.basic.route.start;

public class WalkStrategy implements MoveStrategy {
    @Override
    public int minutes(int km) {
        return km * 15;
    }
}
