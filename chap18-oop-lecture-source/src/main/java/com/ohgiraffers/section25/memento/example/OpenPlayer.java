package com.ohgiraffers.section25.memento.example;

public class OpenPlayer {

    private int stage = 1;
    private int hp = 100;

    public void advance() {
        stage = stage + 1;
        hp = hp - 40;
    }

    public int getStage() {
        return stage;
    }

    public int getHp() {
        return hp;
    }

    public void setStage(int stage) {
        this.stage = stage;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }
}