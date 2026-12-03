package com.ohgiraffers.section10.strategy.basic.battle.start;

/* 전략 인터페이스: 공격력을 받아 피해량을 돌려준다. 이 파일은 그대로 쓴다. */
public interface AttackStrategy {

    int damage(int power);
}