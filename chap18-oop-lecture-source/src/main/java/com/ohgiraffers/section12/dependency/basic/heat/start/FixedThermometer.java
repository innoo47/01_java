package com.ohgiraffers.section12.dependency.basic.heat.start;

public class FixedThermometer implements Thermometer {

    private int value;

    public FixedThermometer(int value) {
        this.value = value;
    }

    @Override
    public int read() {
        return value;
    }
}
