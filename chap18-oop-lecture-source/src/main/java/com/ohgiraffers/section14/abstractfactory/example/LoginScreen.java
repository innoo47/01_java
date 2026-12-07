package com.ohgiraffers.section14.abstractfactory.example;

/* 테마 팩토리를 생성자로 받는다. 받은 팩토리가 만든 버튼과 글자 상자를 쓰기만 하고, 어떤 테마인지는 모른다. */
public class LoginScreen {

    private ThemeFactory factory;

    public LoginScreen(ThemeFactory factory) {
        this.factory = factory;
    }

    public void show() {
        Button button = factory.createButton();
        TextBox textBox = factory.createTextBox();
        System.out.println("로그인 화면: " + button.draw() + " · " + textBox.draw());
    }
}