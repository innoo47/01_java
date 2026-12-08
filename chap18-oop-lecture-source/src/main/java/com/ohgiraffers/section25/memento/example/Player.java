package com.ohgiraffers.section25.memento.example;

public class Player {

    private int stage = 1;
    private int hp = 100;

    public void advance() {
        stage = stage + 1;
        hp = hp - 40;
    }

    public void show(String label) {
        System.out.println(label + ": " + stage + "단계, 체력 " + hp);
    }

    public SavePoint save() {
        return new SavePoint(stage, hp);
    }

    public void restore(SavePoint point) {
        stage = point.getStage();
        hp = point.getHp();
    }
}