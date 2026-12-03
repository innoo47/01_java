package com.ohgiraffers.section10.strategy.basic.taxi.start;

public class Application {

    public static void main(String[] args) {

        /* 요금 계산 방법을 TaxiMeter에 넘긴다. 이 문제에서 TaxiMeter는 고치지 않는다. */
        // TODO 단계 1: FarePolicy를 구현하고 기본 요금의 1.2배를 돌려주는 NightFare 클래스를 만든다
        TaxiMeter meter = new TaxiMeter(new BasicFare());
        System.out.println("기본 요금 5km: " + meter.charge(5) + "원");

        // TODO 단계 2: 이 줄 아래에 심야 요금(NightFare)으로 바꿔 끼우는 줄을 넣는다
        meter.setPolicy(new NightFare());
        // TODO 단계 3: 그 아래에 「심야 요금 5km」를 출력하는 줄을 넣는다
        System.out.println("심야 요금 5km: " + meter.charge(5) + "원");
    }
}