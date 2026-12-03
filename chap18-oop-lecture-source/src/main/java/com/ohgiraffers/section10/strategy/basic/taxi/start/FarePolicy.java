package com.ohgiraffers.section10.strategy.basic.taxi.start;

/* 전략 인터페이스: 거리(km)를 받아 요금(원)을 돌려준다. 이 파일은 그대로 쓴다. */
public interface FarePolicy {

    int fare(int km);
}