package com.ohgiraffers.section08.observer.basic.lambdalistener.start;

public class Alarm implements TemperatureListener {

    @Override
    public void update(int temperature) {
        if (temperature > 30) {
            System.out.println("경보: 30도를 넘었습니다");
        }
    }
}