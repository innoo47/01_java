package com.ohgiraffers.section27.templatemethod.example;

public class Application2 {

    public static void main(String[] args) {

        /* 템플릿 메소드: 순서는 상위 클래스 Cook의 cook()이 정하고, 하위 클래스는 다른 두 단계만 채운다. */
        System.out.println("[라면]");
        new RamenCook().cook();

        System.out.println("[파스타]");
        new PastaCook().cook();
    }
}