package com.ohgiraffers.section14.abstractfactory.basic.theme.start;

public class LightButton implements Button {

    @Override
    public String draw() {
        return "밝은 버튼";
    }
}