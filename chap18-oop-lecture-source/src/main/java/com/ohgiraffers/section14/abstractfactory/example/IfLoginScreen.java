package com.ohgiraffers.section14.abstractfactory.example;

/* 추상 팩토리를 쓰기 전: 테마 글자를 if로 확인해서 버튼과 글자 상자를 따로 고른다. */
public class IfLoginScreen {

    public void show(String theme) {
        Button button = new LightButton();
        if (theme.equals("어둡게")) {
            button = new DarkButton();
        }
        TextBox textBox = new LightTextBox();
        if (theme.equals("어둡게")) {
            textBox = new DarkTextBox();
        }
        System.out.println("로그인 화면: " + button.draw() + " · " + textBox.draw());
    }
}