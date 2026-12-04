package com.ohgiraffers.section12.dependency.example;

/* 안에서 EmailSender를 직접 만든다. 문자로 보내려면 이 클래스를 고쳐야 한다. */
public class EmailOnlyNotifier {

    private EmailSender sender = new EmailSender();

    public void notice(String text) {
        sender.send(text);
    }
}