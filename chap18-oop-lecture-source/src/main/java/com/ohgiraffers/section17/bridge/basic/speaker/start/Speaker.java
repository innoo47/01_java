package com.ohgiraffers.section17.bridge.basic.speaker.start;

public class Speaker implements Device {
    @Override
    public String turnOn() {
        return "스피커 켜기";
    }
}
