package com.ohgiraffers.section12.dependency.basic.heat.start;

/* 온도계를 안에서 직접 만든다. 33도 이상일 때 경보가 나오는지 보려면 방이 더워질 때까지 기다려야 한다. */
public class HeatAlarm {

    // TODO 단계 3: 필드 타입을 Thermometer로 바꾸고, 온도계를 생성자로 받는다(이어서 Application도 고친다)
    private Thermometer thermometer;

    public HeatAlarm(Thermometer thermometer) {
        this.thermometer = thermometer;
    }

    public void check() {
        int temperature = thermometer.read();
        if (temperature >= 33) {
            System.out.println("폭염 경보: " + temperature + "도");
        } else {
            System.out.println("정상: " + temperature + "도");
        }
    }
}