package com.ohgiraffers.section11.solid.example;

public class Sparrow implements Mover {

    @Override
    public String name() {
        return "참새";
    }

    @Override
    public String move() {
        return "날기";
    }
}