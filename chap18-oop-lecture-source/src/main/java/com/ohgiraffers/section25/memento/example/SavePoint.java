package com.ohgiraffers.section25.memento.example;

public class SavePoint {

    private final int stage;
    private final int hp;

    public SavePoint(int stage, int hp) {
        this.stage = stage;
        this.hp = hp;
    }

    public int getStage() {
        return stage;
    }

    public int getHp() {
        return hp;
    }
}