package com.ohgiraffers.section16.prototype.example;

import java.util.ArrayList;
import java.util.List;

/* 프로토타입을 쓰기 전: 복사하는 메소드가 없다. 다른 클래스가 getter로 값을 꺼내 새 객체에 넣어야 복사된다. */
public class PlainSurvey {

    private String title;
    private List<String> questions = new ArrayList<>();

    public PlainSurvey(String title) {
        this.title = title;
    }

    public void addQuestion(String question) {
        questions.add(question);
    }

    public List<String> getQuestions() {
        return questions;
    }

    public void print() {
        System.out.println(title + ": 질문 " + questions.size() + "개");
    }
}