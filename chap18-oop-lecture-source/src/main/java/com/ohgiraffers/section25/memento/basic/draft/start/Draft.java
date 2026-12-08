package com.ohgiraffers.section25.memento.basic.draft.start;

/* 저장 객체: 임시 저장한 순간의 글을 담는다. 이 파일은 고치지 않는다. */
public class Draft {

    private final String text;

    public Draft(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}