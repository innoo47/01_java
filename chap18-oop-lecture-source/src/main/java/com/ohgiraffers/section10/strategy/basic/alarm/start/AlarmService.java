package com.ohgiraffers.section10.strategy.basic.alarm.start;

/* 할 일 알림을 보낸다. 보내는 방법(전략)을 글자로 받아 이 클래스가 직접 고른다. */
public class AlarmService {

    private MessageSender sender;

    // TODO 단계 3: 쓰는 곳이 없어진 이 메소드를 지운다


    // TODO 단계 1: MessageSender 객체를 받아 필드에 넣는 setSender(MessageSender sender) 메소드를 만든다
    public void setSender(MessageSender sender) {
        this.sender = sender;
    }

    public void remind(String task) {
        sender.send("할 일 알림 - " + task);
    }
}