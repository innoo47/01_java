package com.ohgiraffers.section11.solid.basic.parking.start;

public class FeeCalculator {

    public int fee(int minutes) {
        int fee = 1000;
        if (minutes > 30) {
            fee = fee + (minutes - 30) / 10 * 500;
        }
        if (fee > 10000) {
            fee = 10000;
        }
        return fee;
    }
}
