package com.ohgiraffers.section08.observer.basic.oven.start;

import java.util.ArrayList;
import java.util.List;

/* 이 클래스는 고치지 않는다. 주체: 요리가 끝나면 등록된 리스너에게 차례로 알린다. */
public class Oven {

    private List<OvenListener> listeners = new ArrayList<>();

    public void addListener(OvenListener listener) {
        listeners.add(listener);
    }

    public void finish(String dish) {
        System.out.println("오븐: " + dish + " 완료");
        for (OvenListener listener : listeners) {
            listener.onDone(dish);
        }
    }
}