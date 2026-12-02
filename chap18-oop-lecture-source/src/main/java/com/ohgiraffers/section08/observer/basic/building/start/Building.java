package com.ohgiraffers.section08.observer.basic.building.start;

import java.util.ArrayList;
import java.util.List;

/* 주체: 층마다 등록된 스피커에 방송한다. 스피커 하나가 고장 나도 다음 스피커로 넘어간다. */
public class Building {

    private List<AnnounceListener> listeners = new ArrayList<>();

    public void addListener(AnnounceListener listener) {
        listeners.add(listener);
    }

    public void announce(String message) {
        // TODO 단계 1: 반복문 위에 실패 수를 세는 변수 failCount를 0으로 만든다
        int failCount = 0;
        for (AnnounceListener listener : listeners) {
            try {
                listener.onAnnounce(message);
            } catch (RuntimeException e) {
                System.out.println("알림 실패: " + e.getMessage());
                // TODO 단계 2: 실패할 때마다 failCount를 1 늘린다
                failCount++;
            }
        }
        // TODO 단계 3: 반복문이 끝난 뒤 "실패한 알림 수: " + failCount를 출력한다
        System.out.println("실패한 알림 수: "+ failCount);
    }
}