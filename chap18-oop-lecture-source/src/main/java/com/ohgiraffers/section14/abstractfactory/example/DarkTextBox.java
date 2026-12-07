package com.ohgiraffers.section14.abstractfactory.example;

public class DarkTextBox implements TextBox {

    @Override
    public String draw() {
        return "어두운 글자 상자";
    }
}