package com.ohgiraffers.section08.observer.basic.lambdalistener.start;

public class Application {

    public static void main(String[] args) {

        /* 온도계는 TemperatureListener 목록만 안다. 알림 받을 객체는 Application에서 등록한다. */
        Thermometer thermometer = new Thermometer();
        thermometer.addListener(new Screen());
        thermometer.addListener(new Alarm());
        thermometer.addListener(temperature -> System.out.println("기록: " + temperature + "도"));
        thermometer.addListener(temperature -> System.out.println("람다 알림: " + temperature + "도"));

        thermometer.setTemperature(31);
    }
}