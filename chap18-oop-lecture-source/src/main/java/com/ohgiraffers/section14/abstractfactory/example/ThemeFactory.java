package com.ohgiraffers.section14.abstractfactory.example;

/* 추상 팩토리: 한 테마에서 함께 쓰는 버튼과 글자 상자를 만드는 메소드를 한 인터페이스에 모은다. */
public interface ThemeFactory {

    Button createButton();

    TextBox createTextBox();
}