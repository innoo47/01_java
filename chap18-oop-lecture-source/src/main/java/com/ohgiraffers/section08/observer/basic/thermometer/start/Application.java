package com.ohgiraffers.section08.observer.basic.thermometer.start;

public class Application {

    public static void main(String[] args) {

        /* 온도계가 화면과 경보를 직접 부른다. 새로 만든 Recorder(기록)도 알림을 받게 하려 한다. */
        // TODO 단계 1: 같은 패키지에 update(int temperature) 메소드 하나를 가진 인터페이스 TemperatureListener를 만든다
        // TODO 단계 2: Screen, Alarm, Recorder 선언 줄에 implements TemperatureListener를 붙인다
        Thermometer thermometer = new Thermometer();
        // TODO 단계 4: 화면, 경보, 기록 객체를 addListener로 등록한다
        thermometer.addListener(new Screen());
        thermometer.addListener(new Alarm());
        thermometer.addListener(new Recorder());

        thermometer.setTemperature(31);
    }
}