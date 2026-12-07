package com.ohgiraffers.section17.bridge.example;

public class SmartRemote extends BasicRemote {

    public SmartRemote(Device device) {
        super(device);
    }

    public String reserve(int minutes) {
        return minutes + "분 뒤 " + on();
    }
}