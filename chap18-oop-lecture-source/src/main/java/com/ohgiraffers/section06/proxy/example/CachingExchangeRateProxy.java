package com.ohgiraffers.section06.proxy.example;

import java.util.HashMap;
import java.util.Map;

/* 캐시 프록시: 실제 객체와 같은 인터페이스를 구현하고, 한 번 받은 값은 기억해 두었다가 돌려준다. */
public class CachingExchangeRateProxy implements ExchangeRate {

    private ExchangeRate target;
    private Map<String, Integer> cache = new HashMap<>();

    public CachingExchangeRateProxy(ExchangeRate target) {
        this.target = target;
    }

    @Override
    public int rate(String currency) {
        if (!cache.containsKey(currency)) {
            cache.put(currency, target.rate(currency));
        }
        return cache.get(currency);
    }
}