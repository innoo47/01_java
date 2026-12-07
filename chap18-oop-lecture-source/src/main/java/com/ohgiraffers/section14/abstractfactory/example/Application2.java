package com.ohgiraffers.section14.abstractfactory.example;

public class Application2 {

    public static void main(String[] args) {

        /* 추상 팩토리 패턴: 함께 쓰는 객체 여러 개를 한 묶음으로 만든다. 어떤 테마를 쓸지는 조립 코드가 팩토리 객체로 고른다. */
        LoginScreen light = new LoginScreen(new LightThemeFactory());
        LoginScreen dark = new LoginScreen(new DarkThemeFactory());

        light.show();
        dark.show();
    }
}