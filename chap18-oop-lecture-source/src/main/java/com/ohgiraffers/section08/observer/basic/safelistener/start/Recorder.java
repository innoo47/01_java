package com.ohgiraffers.section08.observer.basic.safelistener.start;

public class Recorder implements TemperatureListener {

    @Override
    public void update(int temperature) {
        System.out.println("기록: " + temperature + "도");
    }
}