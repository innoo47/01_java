package com.ohgiraffers.section10.strategy.basic.battle.start;

/* 칼 공격: 공격력만큼 피해를 준다. 이 파일은 고치지 않는다. */
public class SwordAttack implements AttackStrategy {

    @Override
    public int damage(int power) {
        return power;
    }
}