package com.ohgiraffers.section08.observer.basic.building.start;

public class Speaker implements AnnounceListener {

    private String floor;

    public Speaker(String floor) {
        this.floor = floor;
    }

    @Override
    public void onAnnounce(String message) {
        System.out.println(floor + " 스피커: " + message);
    }
}