package com.ohgiraffers.section06.proxy.example;

/* 다른 서버에서 환율을 받아 온다고 가정한 클래스다. 부를 때마다 원격 호출 수가 늘어난다. */
public class RemoteExchangeRate implements ExchangeRate {

    private int callCount = 0;

    @Override
    public int rate(String currency) {
        callCount++;
        if (currency.equals("USD")) {
            return 1400;
        } else if (currency.equals("JPY")) {
            return 900;
        }
        return 0;
    }

    public int getCallCount() {
        return callCount;
    }
}