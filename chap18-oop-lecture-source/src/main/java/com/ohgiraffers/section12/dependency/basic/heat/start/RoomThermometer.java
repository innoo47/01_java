package com.ohgiraffers.section12.dependency.basic.heat.start;

/* 실제 방 온도계라고 생각한다. 지금 방 온도는 26도다. */
public class RoomThermometer implements Thermometer {

    @Override
    public int read() {
        return 26;
    }
}