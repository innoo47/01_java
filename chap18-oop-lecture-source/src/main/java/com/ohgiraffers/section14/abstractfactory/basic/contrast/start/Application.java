package com.ohgiraffers.section14.abstractfactory.basic.contrast.start;

public class Application {

    public static void main(String[] args) {

        /* 어떤 테마를 쓸지는 이 조립 코드가 팩토리 객체로 고른다. */
        // TODO 단계 1: 같은 패키지에 Button을 구현하는 HighContrastButton과 TextBox를 구현하는 HighContrastTextBox를 만든다
        // TODO 단계 2: 같은 패키지에 ThemeFactory를 구현하고 고대비 버튼과 고대비 글자 상자를 만드는 HighContrastThemeFactory를 만든다
        NoticeScreen light = new NoticeScreen(new LightThemeFactory());

        light.show();
        // TODO 단계 3: 이 줄 아래에 고대비 팩토리를 받는 알림 화면을 만드는 줄과 그 화면의 show를 부르는 줄을 넣는다
        NoticeScreen contrast = new NoticeScreen(new HighContrastThemeFactory());
        contrast.show();
    }
}