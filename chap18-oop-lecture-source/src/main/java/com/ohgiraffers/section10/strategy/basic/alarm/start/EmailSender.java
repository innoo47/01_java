package com.ohgiraffers.section10.strategy.basic.alarm.start;

/* 이 파일은 고치지 않는다. */
public class EmailSender implements MessageSender {

    @Override
    public void send(String text) {
        System.out.println("메일: " + text);
    }
}