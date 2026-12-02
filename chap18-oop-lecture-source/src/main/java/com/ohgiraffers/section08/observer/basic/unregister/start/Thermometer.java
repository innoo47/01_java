package com.ohgiraffers.section08.observer.basic.unregister.start;

import java.util.ArrayList;
import java.util.List;

public class Thermometer {

    private List<TemperatureListener> listeners = new ArrayList<>();

    public void addListener(TemperatureListener listener) {
        listeners.add(listener);
    }

    public void removeListener(TemperatureListener listener) {
        listeners.remove(listener);
    }

    public void setTemperature(int temperature) {
        for (TemperatureListener listener : listeners) {
            listener.update(temperature);
        }
    }
}