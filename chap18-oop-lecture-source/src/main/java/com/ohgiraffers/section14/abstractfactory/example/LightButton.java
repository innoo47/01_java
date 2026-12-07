package com.ohgiraffers.section14.abstractfactory.example;

public class LightButton implements Button {

    @Override
    public String draw() {
        return "밝은 버튼";
    }
}