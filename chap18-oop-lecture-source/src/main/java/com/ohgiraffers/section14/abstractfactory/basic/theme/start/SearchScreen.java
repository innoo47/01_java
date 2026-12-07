package com.ohgiraffers.section14.abstractfactory.basic.theme.start;

public class SearchScreen {

    private ThemeFactory factory;

    // TODO 단계 4: 생성자가 테마 글자 대신 ThemeFactory 객체를 받게 하고, show가 받은 팩토리에게 버튼과 글자 상자를 만들게 한다
    public SearchScreen(ThemeFactory factory) {
        this.factory = factory;
    }

    public void show() {
        Button button = factory.createButton();
        TextBox textBox = factory.createTextBox();
        System.out.println("검색 화면: " + button.draw() + " · " + textBox.draw());
    }
}