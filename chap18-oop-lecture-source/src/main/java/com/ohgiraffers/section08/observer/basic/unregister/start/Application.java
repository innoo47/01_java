package com.ohgiraffers.section08.observer.basic.unregister.start;

public class Application {

    public static void main(String[] args) {

        /* 메소드가 하나뿐인 리스너는 클래스를 만들지 않고 람다로 등록할 수 있다. Thermometer는 고치지 않았다. */
        Thermometer thermometer = new Thermometer();
        Alarm alarm = new Alarm();
        thermometer.addListener(new Screen());
        thermometer.addListener(alarm);
        thermometer.addListener(temperature -> System.out.println("기록: " + temperature + "도"));
        thermometer.addListener(temperature -> System.out.println("람다 알림: " + temperature + "도"));
        thermometer.setTemperature(31);

        thermometer.removeListener(alarm);
        System.out.println("---- 경보 해제 뒤 ----");
        thermometer.setTemperature(32);
    }
}