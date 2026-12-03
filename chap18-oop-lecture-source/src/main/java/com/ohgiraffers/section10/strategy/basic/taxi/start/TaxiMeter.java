package com.ohgiraffers.section10.strategy.basic.taxi.start;

/* 전략을 쓰는 쪽(콘텍스트): 요금 계산을 FarePolicy 객체에게 맡긴다. 이 파일은 고치지 않는다. */
public class TaxiMeter {

    private FarePolicy policy;

    public TaxiMeter(FarePolicy policy) {
        this.policy = policy;
    }

    public void setPolicy(FarePolicy policy) {
        this.policy = policy;
    }

    public int charge(int km) {
        return policy.fare(km);
    }
}