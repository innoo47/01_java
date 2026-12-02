package com.ohgiraffers.section08.observer.basic.doorbell.start;

import java.util.ArrayList;
import java.util.List;

/* 이 클래스는 고치지 않는다. 주체: 초인종이 울리면 등록된 리스너에게 차례로 알린다. */
public class Doorbell {

    private List<BellListener> listeners = new ArrayList<>();

    public void addListener(BellListener listener) {
        listeners.add(listener);
    }

    public void ring(String visitor) {
        for (BellListener listener : listeners) {
            listener.onRing(visitor);
        }
    }
}