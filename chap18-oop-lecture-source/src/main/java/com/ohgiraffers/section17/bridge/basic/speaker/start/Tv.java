package com.ohgiraffers.section17.bridge.basic.speaker.start;

public class Tv implements Device {

    @Override
    public String turnOn() {
        return "TV 켜기";
    }
}