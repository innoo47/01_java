package com.ohgiraffers.section06.proxy.example;

public class Application2 {

    public static void main(String[] args) {

        /*
         * 프록시 패턴
         *     실제 객체와 같은 인터페이스를 구현한 대리 객체(프록시)를 앞에 두고, 호출을 먼저 받아 처리한다.
         *     부르는 쪽 코드는 그대로이고, 어떤 객체를 넘기는지만 바뀐다.
         * */
        RemoteExchangeRate remote = new RemoteExchangeRate();
        ExchangeRate exchangeRate = new CachingExchangeRateProxy(remote);

        System.out.println("USD: " + exchangeRate.rate("USD"));
        System.out.println("JPY: " + exchangeRate.rate("JPY"));
        System.out.println("USD: " + exchangeRate.rate("USD"));
        System.out.println("USD: " + exchangeRate.rate("USD"));
        System.out.println("원격 호출 수: " + remote.getCallCount());
    }
}