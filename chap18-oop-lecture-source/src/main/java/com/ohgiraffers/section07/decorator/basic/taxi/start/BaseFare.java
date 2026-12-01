package com.ohgiraffers.section07.decorator.basic.taxi.start;

public class BaseFare implements Fare {

    @Override
    public int amount() {
        return 10000;
    }
}