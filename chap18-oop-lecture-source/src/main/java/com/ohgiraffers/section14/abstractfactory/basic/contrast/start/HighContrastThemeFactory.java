package com.ohgiraffers.section14.abstractfactory.basic.contrast.start;

public class HighContrastThemeFactory implements ThemeFactory {
    @Override
    public Button createButton() {
        return new HighContrastButton();
    }

    @Override
    public TextBox createTextBox() {
        return new HighContrastTextBox();
    }
}
