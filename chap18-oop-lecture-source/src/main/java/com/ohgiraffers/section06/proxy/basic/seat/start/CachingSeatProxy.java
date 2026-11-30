package com.ohgiraffers.section06.proxy.basic.seat.start;

import java.util.HashMap;
import java.util.Map;

/* 캐시 프록시: 한 번 조회한 남은 좌석 수를 기억해 두었다가 돌려준다. */
public class CachingSeatProxy implements SeatService {

    private SeatService target;
    private Map<String, Integer> cache = new HashMap<>();

    public CachingSeatProxy(SeatService target) {
        this.target = target;
    }

    @Override
    public int remaining(String show) {
        if (!cache.containsKey(show)) {
            cache.put(show, target.remaining(show));
        }
        return cache.get(show);
    }

    // TODO 단계 1: 그 공연의 기억한 값을 cache에서 지우는 void refresh(String show) 메소드를 만든다
    public void refresh(String show) {
        cache.remove(show);
    }
}