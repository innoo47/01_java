package com.ohgiraffers.section10.strategy.basic.alarm.start;

/* 전략 인터페이스: 글을 받아 보낸다. 이 파일은 그대로 쓴다. */
public interface MessageSender {

    void send(String text);
}