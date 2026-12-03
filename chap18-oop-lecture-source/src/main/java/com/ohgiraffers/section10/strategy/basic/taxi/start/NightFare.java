package com.ohgiraffers.section10.strategy.basic.taxi.start;

public class NightFare implements FarePolicy {
    @Override
    public int fare(int km) {
        return (4800 + km * 1000) * 120 / 100;
    }
}
