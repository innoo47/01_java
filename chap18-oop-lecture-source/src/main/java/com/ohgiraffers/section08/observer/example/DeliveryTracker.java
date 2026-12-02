package com.ohgiraffers.section08.observer.example;

import java.util.ArrayList;
import java.util.List;

/* 주체: 등록된 리스너 목록을 가지고, 배송 상태가 바뀌면 등록 순서대로 알린다. */
public class DeliveryTracker {

    private List<DeliveryListener> listeners = new ArrayList<>();

    public void addListener(DeliveryListener listener) {
        listeners.add(listener);
    }

    public void removeListener(DeliveryListener listener) {
        listeners.remove(listener);
    }

    public int listenerCount() {
        return listeners.size();
    }

    public void changeStatus(String status) {
        for (DeliveryListener listener : listeners) {
            listener.onChanged(status);
        }
    }
}