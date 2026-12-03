package com.ohgiraffers.section10.strategy.example;

/* 전략 인터페이스: 결제 금액에서 적립할 포인트를 계산한다. */
public interface PointPolicy {

    int points(int amount);
}