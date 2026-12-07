package com.ohgiraffers.section14.abstractfactory.basic.theme.start;

public class DarkTextBox implements TextBox {

    @Override
    public String draw() {
        return "어두운 글자 상자";
    }
}