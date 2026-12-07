package com.ohgiraffers.section19.flyweight.example;

public class Application1 {

    public static void main(String[] args) {

        /* 플라이웨이트를 쓰기 전: 나무를 심을 때마다 같은 종류 값을 담은 객체를 새로 만든다. */
        new PlainTree("소나무", "초록", 1, 2).draw();
        new PlainTree("단풍나무", "빨강", 3, 4).draw();
        new PlainTree("소나무", "초록", 5, 1).draw();
        new PlainTree("소나무", "초록", 7, 3).draw();
    }
}