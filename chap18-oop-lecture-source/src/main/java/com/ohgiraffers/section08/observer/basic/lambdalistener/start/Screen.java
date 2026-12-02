package com.ohgiraffers.section08.observer.basic.lambdalistener.start;

public class Screen implements TemperatureListener {

    @Override
    public void update(int temperature) {
        System.out.println("화면: " + temperature + "도");
    }
}