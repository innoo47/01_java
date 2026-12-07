package com.ohgiraffers.section14.abstractfactory.basic.contrast.start;

public class HighContrastTextBox implements TextBox {
    @Override
    public String draw() {
        return "고대비 글자 상자";
    }
}
