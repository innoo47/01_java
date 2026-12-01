package com.ohgiraffers.section07.decorator.basic.message.start;

public class UrgentMessage implements Message {

    private Message inner;

    public UrgentMessage(Message inner) {
        this.inner = inner;
    }

    @Override
    public String text() {
        return "[긴급] " + inner.text();
    }
}
