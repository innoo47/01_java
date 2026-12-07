package com.ohgiraffers.section17.bridge.example;

public class SmartRadioRemote extends BasicRadioRemote {

    public String reserve(int minutes) {
        return minutes + "분 뒤 " + on();
    }
}