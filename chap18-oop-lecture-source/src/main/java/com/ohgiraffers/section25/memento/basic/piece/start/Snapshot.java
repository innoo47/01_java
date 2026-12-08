package com.ohgiraffers.section25.memento.basic.piece.start;

public class Snapshot {

    private final int position;
    private final int coins;

    public Snapshot(int position, int coins) {
        this.position = position;
        this.coins = coins;
    }

    public int getPosition() {
        return position;
    }

    public int getCoins() {
        return coins;
    }
}
