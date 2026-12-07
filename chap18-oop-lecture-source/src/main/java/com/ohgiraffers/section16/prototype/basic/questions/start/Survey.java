package com.ohgiraffers.section16.prototype.basic.questions.start;

import java.util.ArrayList;
import java.util.List;

/* 설문 양식이다. copy()가 복사 생성자로 자기 자신을 복사한다. */
public class Survey {

    private String title;
    private List<String> questions = new ArrayList<>();

    public Survey(String title) {
        this.title = title;
    }

    private Survey(Survey other) {
        this.title = other.title;
        // TODO 단계 2: 아래 줄이 원본의 목록을 그대로 받지 않고, 같은 질문을 담은 새 목록을 만들게 바꾼다
        this.questions = new ArrayList<>(other.questions);
    }

    public Survey copy() {
        return new Survey(this);
    }

    public void addQuestion(String question) {
        questions.add(question);
    }

    public void changeTitle(String title) {
        this.title = title;
    }

    /* 두 설문 양식이 같은 목록 객체를 쓰는지 ==로 비교한다. */
    public boolean sharesQuestionsWith(Survey other) {
        return questions == other.questions;
    }

    public void print() {
        System.out.println(title + ": 질문 " + questions.size() + "개");
    }
}