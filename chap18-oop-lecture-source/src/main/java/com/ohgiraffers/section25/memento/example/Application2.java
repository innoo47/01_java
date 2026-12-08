package com.ohgiraffers.section25.memento.example;

public class Application2 {

    public static void main(String[] args) {

        Player player = new Player();
        SavePoint point = player.save();

        player.advance();
        player.show("진행");

        player.restore(point);
        player.show("되돌림");
    }
}