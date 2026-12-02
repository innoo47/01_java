package com.ohgiraffers.section08.observer.basic.safelistener.start;

import java.util.ArrayList;
import java.util.List;

public class Thermometer {

    private List<TemperatureListener> listeners = new ArrayList<>();

    public void addListener(TemperatureListener listener) {
        listeners.add(listener);
    }

    public void setTemperature(int temperature) {
        for (TemperatureListener listener : listeners) {
            // TODO 단계 2: 아래 줄을 try로 감싸고, catch (RuntimeException e)에서 "알림 실패: " + e.getMessage()를 출력한다
            try {
                listener.update(temperature);
            } catch (RuntimeException e) {
                System.out.println("알림 실패: " + e.getMessage());
            }
        }
    }
}