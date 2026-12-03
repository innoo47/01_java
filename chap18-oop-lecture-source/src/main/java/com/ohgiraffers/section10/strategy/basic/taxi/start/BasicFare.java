package com.ohgiraffers.section10.strategy.basic.taxi.start;

/* 기본 요금: 기본 4800원에 1km마다 1000원을 더한다. 이 파일은 고치지 않는다. */
public class BasicFare implements FarePolicy {

    @Override
    public int fare(int km) {
        return 4800 + km * 1000;
    }
}