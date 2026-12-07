package com.ohgiraffers.section14.abstractfactory.example;

public class Application1 {

    public static void main(String[] args) {

        /* 추상 팩토리를 쓰기 전: IfLoginScreen이 테마 글자로 버튼과 글자 상자를 하나씩 고른다. */
        IfLoginScreen screen = new IfLoginScreen();
        screen.show("밝게");
        screen.show("어둡게");
    }
}