package com.ohgiraffers.section14.abstractfactory.basic.theme.start;

public class Application {

    public static void main(String[] args) {

        // TODO 단계 1: 같은 패키지에 createButton()과 createTextBox()를 가진 ThemeFactory 인터페이스를 만든다
        // TODO 단계 2: 같은 패키지에 ThemeFactory를 구현하고 밝은 버튼과 밝은 글자 상자를 만드는 LightThemeFactory 클래스를 만든다
        // TODO 단계 3: 같은 패키지에 ThemeFactory를 구현하고 어두운 버튼과 어두운 글자 상자를 만드는 DarkThemeFactory 클래스를 만든다
        SearchScreen light = new SearchScreen(new LightThemeFactory());
        SearchScreen dark = new SearchScreen(new DarkThemeFactory());

        light.show();
        dark.show();
    }
}