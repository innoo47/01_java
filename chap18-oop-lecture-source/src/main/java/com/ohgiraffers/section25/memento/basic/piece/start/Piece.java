package com.ohgiraffers.section25.memento.basic.piece.start;

/* 보드게임의 말이다. 지금은 다른 클래스가 getter로 값을 꺼내 두었다가 setter로 다시 넣어 되돌린다. */
// TODO 단계 2: 지금 위치와 동전을 Snapshot에 담아 돌려주는 save()와, Snapshot의 값으로 돌아가는 restore(Snapshot snapshot)를 만든다
public class Piece {

    private int position = 3;
    private int coins = 20;

    public void roll(int count) {
        position = position + count;
        coins = coins + 10;
    }

    public int getPosition() {
        return position;
    }

    public int getCoins() {
        return coins;
    }

    public Snapshot save() {
        return new Snapshot(position, coins);
    }

    public void restore(Snapshot snapshot) {
        this.position = snapshot.getPosition();
        this.coins = snapshot.getCoins();
    }

    // TODO 단계 6: 이제 아무도 부르지 않는 아래 두 메소드를 지운다

}