package com.ohgiraffers.section13.factorymethod.basic.transport.start;

public class Truck implements Transport {

    @Override
    public String move(String item) {
        return "트럭이 " + item + " 상자를 도로로 나른다";
    }
}