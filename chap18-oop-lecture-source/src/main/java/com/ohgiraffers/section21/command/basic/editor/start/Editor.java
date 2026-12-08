package com.ohgiraffers.section21.command.basic.editor.start;

import java.util.ArrayList;
import java.util.List;

/* 단어를 차례로 담는 글쓰기 편집기다. 이 파일은 고치지 않는다. */
public class Editor {

    private List<String> words = new ArrayList<>();

    public void write(String word) {
        words.add(word);
    }

    public void eraseLast() {
        words.remove(words.size() - 1);
    }

    public void show() {
        System.out.println("문서: " + words);
    }
}