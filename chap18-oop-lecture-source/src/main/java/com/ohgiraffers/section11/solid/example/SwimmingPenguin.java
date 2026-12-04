package com.ohgiraffers.section11.solid.example;

public class SwimmingPenguin implements Mover {

    @Override
    public String name() {
        return "펭귄";
    }

    @Override
    public String move() {
        return "헤엄";
    }
}