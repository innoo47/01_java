package com.ohgiraffers.section08.observer.basic.safelistener.start;

public class Application {

    public static void main(String[] args) {

        /* 화면 리스너가 예외를 던지면 온도계가 멈춰서, 뒤에 등록한 기록 리스너가 알림을 받지 못한다. */
        Thermometer thermometer = new Thermometer();
        thermometer.addListener(new BrokenScreen());
        thermometer.addListener(new Recorder());

        // TODO 단계 3: 온도계가 예외를 직접 처리하게 되었으므로, 이 try-catch를 걷어 내고 setTemperature 한 줄만 남긴다
        thermometer.setTemperature(31);
    }
}