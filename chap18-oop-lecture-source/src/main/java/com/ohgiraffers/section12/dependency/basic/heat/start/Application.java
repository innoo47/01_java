package com.ohgiraffers.section12.dependency.basic.heat.start;

public class Application {

    public static void main(String[] args) {

        /* 방 온도계로 폭염 경보를 확인한다. 지금 방은 26도라서 33도 이상일 때의 경보는 확인할 수 없다. */
        // TODO 단계 1: int read() 하나를 가진 인터페이스 Thermometer를 만든다
        // TODO 단계 2: RoomThermometer 선언 줄에 implements Thermometer를 붙인다
        // TODO 단계 4: 생성자로 받은 온도를 그대로 돌려주는 FixedThermometer를 만든다
        // TODO 단계 5: 35도와 33도 FixedThermometer를 넘긴 HeatAlarm으로 경보를 확인한다
        HeatAlarm alarm = new HeatAlarm(new RoomThermometer());
        alarm.check();

        new HeatAlarm(new FixedThermometer(35)).check();
        new HeatAlarm(new FixedThermometer(33)).check();
    }
}