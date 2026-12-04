package com.ohgiraffers.section12.dependency.bookstore.complete;

public class OrderNumberGenerator {

    private static OrderNumberGenerator instance = new OrderNumberGenerator();

    private int seq = 0;

    private OrderNumberGenerator() {
    }

    public static OrderNumberGenerator getInstance() {
        return instance;
    }

    public String next() {
        seq++;
        return "BK-" + String.format("%04d", seq);
    }
}
