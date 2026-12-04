package com.ohgiraffers.section13.factorymethod.basic.transport.start;

public class Ship implements Transport {

    @Override
    public String move(String item) {
        return "배가 " + item + " 상자를 바다로 나른다";
    }
}