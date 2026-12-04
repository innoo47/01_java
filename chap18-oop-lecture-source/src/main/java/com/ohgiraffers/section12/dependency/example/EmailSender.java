package com.ohgiraffers.section12.dependency.example;

public class EmailSender implements MessageSender {

    @Override
    public void send(String text) {
        System.out.println("메일 발송: " + text);
    }
}