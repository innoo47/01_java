package com.ohgiraffers.section25.memento.basic.race.start;

/* 저장 객체: 저장한 순간의 바퀴 수와 연료를 담는다. */
public class Checkpoint {

    private final int lap;
    private final int fuel;
    private final int damage;

    public Checkpoint(int lap, int fuel, int damage) {
        this.lap = lap;
        this.fuel = fuel;
        this.damage = damage;
    }

    public int getLap() {
        return lap;
    }

    public int getFuel() {
        return fuel;
    }

    public int getDamage() {
        return damage;
    }
}