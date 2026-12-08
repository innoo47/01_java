package com.ohgiraffers.section27.templatemethod.example;

public class Application1 {

    public static void main(String[] args) {

        /* 템플릿 메소드를 쓰기 전: 두 요리 클래스가 같은 순서(물 끓이기, 익히기, 맛 내기, 담기)를 각자 복사해 갖는다. */
        System.out.println("[라면]");
        new PlainRamenCook().cook();

        System.out.println("[파스타]");
        new PlainPastaCook().cook();
    }
}