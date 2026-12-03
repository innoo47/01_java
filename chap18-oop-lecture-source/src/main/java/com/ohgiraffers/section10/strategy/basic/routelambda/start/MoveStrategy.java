package com.ohgiraffers.section10.strategy.basic.routelambda.start;

/* 전략 인터페이스: 거리(km)를 받아 예상 시간(분)을 돌려준다. 이 파일은 그대로 쓴다. */
public interface MoveStrategy {

    int minutes(int km);
}