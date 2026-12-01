package com.ohgiraffers.section07.decorator.basic.message.start;

public class PlainMessage implements Message {

    @Override
    public String text() {
        return "배송이 시작되었습니다";
    }
}