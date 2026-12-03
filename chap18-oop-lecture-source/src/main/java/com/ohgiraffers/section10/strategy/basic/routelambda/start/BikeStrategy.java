package com.ohgiraffers.section10.strategy.basic.routelambda.start;

public class BikeStrategy implements MoveStrategy {

    @Override
    public int minutes(int km) {
        return km * 5;
    }
}