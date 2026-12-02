package com.ohgiraffers.section08.observer.basic.building.start;

/* 이 클래스는 고치지 않는다. 고장 난 스피커를 흉내 낸다. 알림을 받으면 예외를 던진다. */
public class BrokenSpeaker implements AnnounceListener {

    private String floor;

    public BrokenSpeaker(String floor) {
        this.floor = floor;
    }

    @Override
    public void onAnnounce(String message) {
        throw new IllegalStateException(floor + " 스피커 고장");
    }
}