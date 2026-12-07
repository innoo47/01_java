package com.ohgiraffers.section17.bridge.example;

public class Tv implements Device {

    @Override
    public String turnOn() {
        return "TV 켜기";
    }
}