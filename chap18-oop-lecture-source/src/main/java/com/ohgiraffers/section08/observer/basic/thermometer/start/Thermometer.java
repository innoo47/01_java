package com.ohgiraffers.section08.observer.basic.thermometer.start;

import java.util.ArrayList;
import java.util.List;

public class Thermometer {

    // TODO 단계 3: TemperatureListener 목록 필드와, 목록에 리스너를 더하는 addListener 메소드를 만든다
    private List<TemperatureListener> listeners = new ArrayList<>();

    public void addListener(TemperatureListener listener) {
        listeners.add(listener);
    }

    public void setTemperature(int temperature) {
        // TODO 단계 5: 아래 두 줄을 목록의 리스너마다 update를 부르는 반복문으로 바꾼다
        for(TemperatureListener listener : listeners) {
            listener.update(temperature);
        }
    }
}