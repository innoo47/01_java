package com.ohgiraffers.section17.bridge.example;

/* 기능 쪽 클래스: 기기를 필드로 갖고, 켜는 일은 그 기기에게 맡긴다. */
public class BasicRemote {

    private Device device;

    public BasicRemote(Device device) {
        this.device = device;
    }

    public String on() {
        return device.turnOn();
    }
}