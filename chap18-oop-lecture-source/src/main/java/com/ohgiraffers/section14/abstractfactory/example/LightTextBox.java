package com.ohgiraffers.section14.abstractfactory.example;

public class LightTextBox implements TextBox {

    @Override
    public String draw() {
        return "밝은 글자 상자";
    }
}