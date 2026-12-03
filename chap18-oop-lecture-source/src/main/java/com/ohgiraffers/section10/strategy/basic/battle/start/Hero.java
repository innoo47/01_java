package com.ohgiraffers.section10.strategy.basic.battle.start;

/* 전략을 쓰는 쪽(콘텍스트): 피해량 계산을 AttackStrategy 객체에게 맡긴다. 이 파일은 고치지 않는다. */
public class Hero {

    private int power;
    private AttackStrategy attack;

    public Hero(int power, AttackStrategy attack) {
        this.power = power;
        this.attack = attack;
    }

    public void setAttack(AttackStrategy attack) {
        this.attack = attack;
    }

    public int attack() {
        return attack.damage(power);
    }
}