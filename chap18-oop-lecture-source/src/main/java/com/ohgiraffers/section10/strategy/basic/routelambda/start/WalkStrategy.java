package com.ohgiraffers.section10.strategy.basic.routelambda.start;

public class WalkStrategy implements MoveStrategy {

    @Override
    public int minutes(int km) {
        return km * 15;
    }
}