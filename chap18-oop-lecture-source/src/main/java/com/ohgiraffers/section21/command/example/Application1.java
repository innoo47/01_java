package com.ohgiraffers.section21.command.example;

public class Application1 {

    public static void main(String[] args) {

        Light light = new Light();
        IfButton onButton = new IfButton("켜기", light);
        IfButton offButton = new IfButton("끄기", light);

        onButton.press();
        offButton.press();
    }
}