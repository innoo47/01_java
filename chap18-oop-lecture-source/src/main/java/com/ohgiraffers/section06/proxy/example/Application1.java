package com.ohgiraffers.section06.proxy.example;

public class Application1 {

    public static void main(String[] args) {

        /* 프록시 없이 원격 환율을 네 번 조회한다. 같은 통화를 다시 물어도 매번 원격으로 간다. */
        RemoteExchangeRate remote = new RemoteExchangeRate();
        ExchangeRate exchangeRate = remote;

        System.out.println("USD: " + exchangeRate.rate("USD"));
        System.out.println("JPY: " + exchangeRate.rate("JPY"));
        System.out.println("USD: " + exchangeRate.rate("USD"));
        System.out.println("USD: " + exchangeRate.rate("USD"));
        System.out.println("원격 호출 수: " + remote.getCallCount());
    }
}