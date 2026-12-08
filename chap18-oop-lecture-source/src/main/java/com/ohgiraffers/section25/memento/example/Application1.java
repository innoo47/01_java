package com.ohgiraffers.section25.memento.example;

public class Application1 {

    public static void main(String[] args) {

        OpenPlayer player = new OpenPlayer();
        int savedStage = player.getStage();
        int savedHp = player.getHp();

        player.advance();
        System.out.println("진행: " + player.getStage() + "단계, 체력 " + player.getHp());

        player.setStage(savedStage);
        player.setHp(savedHp);
        System.out.println("되돌림: " + player.getStage() + "단계, 체력 " + player.getHp());
    }
}