package com.ohgiraffers.section25.memento.basic.draft.start;

/* 글 편집기다. 이 파일은 고치지 않는다. */
public class Editor {

    private String text = "";

    public void type(String words) {
        text = text + words;
    }

    public void show(String label) {
        System.out.println(label + ": " + text);
    }

    public Draft save() {
        return new Draft(text);
    }

    public void restore(Draft draft) {
        text = draft.getText();
    }
}