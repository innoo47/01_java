package com.ohgiraffers.section07.decorator.basic.message.start;

public class SignedMessage implements Message{

    private Message inner;

    public SignedMessage(Message inner) {
        this.inner = inner;
    }

    @Override
    public String text() {
        return inner.text() + " - 고객센터";
    }
}
