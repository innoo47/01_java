package com.ohgiraffers.section10.strategy.basic.alarm.start;

/* 이 파일은 고치지 않는다. */
public class SmsSender implements MessageSender {

    @Override
    public void send(String text) {
        System.out.println("문자: " + text);
    }
}