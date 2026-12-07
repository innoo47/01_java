package com.ohgiraffers.section19.flyweight.example;

public class Application2 {

    public static void main(String[] args) {

        /* 플라이웨이트: 종류 객체는 팩토리에서 받아 함께 쓰고, 위치는 그릴 때 넘긴다. */
        TreeTypeFactory factory = new TreeTypeFactory();
        factory.getType("소나무", "초록").draw(1, 2);
        factory.getType("단풍나무", "빨강").draw(3, 4);
        factory.getType("소나무", "초록").draw(5, 1);
        factory.getType("소나무", "초록").draw(7, 3);
        System.out.println("만든 종류 객체 수: " + factory.getCreatedCount());
    }
}