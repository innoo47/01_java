package com.ohgiraffers.section14.abstractfactory.basic.theme.start;

public class DarkButton implements Button {

    @Override
    public String draw() {
        return "어두운 버튼";
    }
}