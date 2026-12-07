package com.ohgiraffers.section17.bridge.basic.speaker.start;

// 이 파일은 고치지 않는다.
public class BasicRemote {

    private Device device;

    public BasicRemote(Device device) {
        this.device = device;
    }

    public String on() {
        return device.turnOn();
    }
}