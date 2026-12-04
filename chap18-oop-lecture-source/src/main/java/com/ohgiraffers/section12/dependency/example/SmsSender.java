package com.ohgiraffers.section12.dependency.example;

public class SmsSender implements MessageSender {

    @Override
    public void send(String text) {
        System.out.println("문자 발송: " + text);
    }
}