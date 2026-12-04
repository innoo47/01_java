package com.ohgiraffers.section12.dependency.example;

/* 인터페이스 MessageSender만 알고, 어떤 발송기를 쓸지는 생성자로 받는다. */
public class Notifier {

    private MessageSender sender;

    public Notifier(MessageSender sender) {
        this.sender = sender;
    }

    public void notice(String text) {
        sender.send(text);
    }
}