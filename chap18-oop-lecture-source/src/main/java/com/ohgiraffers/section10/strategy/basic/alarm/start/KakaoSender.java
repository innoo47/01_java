package com.ohgiraffers.section10.strategy.basic.alarm.start;

public class KakaoSender implements MessageSender{
    @Override
    public void send(String text) {
        System.out.println("카카오톡: " + text);
    }
}
