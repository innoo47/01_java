package com.ohgiraffers.section21.command.example;

public class Application2 {

    public static void main(String[] args) {

        Light light = new Light();
        Button onButton = new Button(new LightOnCommand(light));
        Button offButton = new Button(new LightOffCommand(light));

        onButton.press();
        offButton.press();
    }
}