package com.ohgiraffers.section21.command.example;

public class IfButton {

    private String action;
    private Light light;

    public IfButton(String action, Light light) {
        this.action = action;
        this.light = light;
    }

    public void press() {
        if (action.equals("켜기")) {
            light.on();
        } else if (action.equals("끄기")) {
            light.off();
        }
    }
}