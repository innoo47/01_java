package com.ohgiraffers.section16.prototype.example;

import java.util.ArrayList;
import java.util.List;

/* 프로토타입 패턴: 설문 양식이 copy()로 자기 자신을 복사한다. 복사에 필요한 필드를 이 클래스 안에서 읽으므로 getter가 없어도 된다. */
public class Survey {

    private String title;
    private List<String> questions = new ArrayList<>();

    public Survey(String title) {
        this.title = title;
    }

    /* 복사 생성자: 같은 클래스의 객체를 받아 그 필드 값으로 새 객체를 만든다. 목록은 새 목록에 담아 원본과 나눠 쓰지 않는다. */
    private Survey(Survey other) {
        this.title = other.title;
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

    public void print() {
        System.out.println(title + ": 질문 " + questions.size() + "개");
    }
}