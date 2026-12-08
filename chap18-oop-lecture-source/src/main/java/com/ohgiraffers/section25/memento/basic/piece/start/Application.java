package com.ohgiraffers.section25.memento.basic.piece.start;

public class Application {

    public static void main(String[] args) {

        /* 주사위를 굴리기 전 상태를 저장해 두고, 함정 칸에 빠지면 그 상태로 되돌린다. */
        // TODO 단계 1: 위치와 동전을 final 필드로 담고 getter만 가진 Snapshot 클래스를 만든다
        Piece piece = new Piece();
        // TODO 단계 3: 이 주석 아래에 piece.save()로 저장 객체를 받는 줄을 넣는다
        Snapshot snapshot = piece.save();
        // TODO 단계 5: 아래 두 줄을 지운다


        piece.roll(4);
        System.out.println("굴린 뒤: " + piece.getPosition() + "칸, 동전 " + piece.getCoins());

        // TODO 단계 4: 아래 두 줄을 restore 한 줄로 바꾼다
        piece.restore(snapshot);
        System.out.println("되돌린 뒤: " + piece.getPosition() + "칸, 동전 " + piece.getCoins());
    }
}