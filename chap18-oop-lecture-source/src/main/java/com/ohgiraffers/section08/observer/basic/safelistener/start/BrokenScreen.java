package com.ohgiraffers.section08.observer.basic.safelistener.start;

/* 화면이 꺼져 있는 상황을 흉내 낸다. 알림을 받으면 예외를 던진다. */
public class BrokenScreen implements TemperatureListener {

    @Override
    public void update(int temperature) {
        throw new IllegalStateException("화면 꺼짐");
    }
}