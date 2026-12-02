package com.ohgiraffers.section08.observer.example;

import java.util.ArrayList;
import java.util.List;

/* 한 리스너의 예외가 다른 리스너를 막지 않도록 리스너마다 예외를 잡는다. */
public class SafeDeliveryTracker {

    private List<DeliveryListener> listeners = new ArrayList<>();

    public void addListener(DeliveryListener listener) {
        listeners.add(listener);
    }

    public void changeStatus(String status) {
        for (DeliveryListener listener : listeners) {
            try {
                listener.onChanged(status);
            } catch (RuntimeException e) {
                System.out.println("알림 실패: " + e.getMessage());
            }
        }
    }
}