package com.ohgiraffers.section17.bridge.example;

public class Radio implements Device {

    @Override
    public String turnOn() {
        return "라디오 켜기";
    }
}