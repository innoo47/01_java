package com.ohgiraffers.section14.abstractfactory.basic.contrast.start;

/* 받은 테마 팩토리가 만든 버튼과 글자 상자를 쓴다. 이 파일은 고치지 않는다. */
public class NoticeScreen {

    private ThemeFactory factory;

    public NoticeScreen(ThemeFactory factory) {
        this.factory = factory;
    }

    public void show() {
        Button button = factory.createButton();
        TextBox textBox = factory.createTextBox();
        System.out.println("알림 화면: " + button.draw() + " · " + textBox.draw());
    }
}