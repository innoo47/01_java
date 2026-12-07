package com.ohgiraffers.section17.bridge.example;

public class SmartTvRemote extends BasicTvRemote {

    public String reserve(int minutes) {
        return minutes + "분 뒤 " + on();
    }
}