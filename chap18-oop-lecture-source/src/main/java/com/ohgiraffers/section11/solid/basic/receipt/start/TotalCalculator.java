package com.ohgiraffers.section11.solid.basic.receipt.start;

public class TotalCalculator {

    public int total(int[] prices) {
        int sum = 0;
        for (int price : prices) {
            sum = sum + price;
        }
        if (sum >= 40000) {
            sum = sum - 1000;
        }
        return sum;
    }

}
