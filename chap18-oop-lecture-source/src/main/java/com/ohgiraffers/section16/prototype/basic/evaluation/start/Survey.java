package com.ohgiraffers.section16.prototype.basic.evaluation.start;

/* 강의 평가 설문 양식이다. 제목과 만점 점수를 가진다. */
public class Survey {

    private String title;
    private int maxScore;

    public Survey(String title, int maxScore) {
        this.title = title;
        this.maxScore = maxScore;
    }

    // TODO 단계 1: 이 아래에 자기와 같은 값을 가진 새 Survey를 돌려주는 public Survey copy() 메소드를 만든다
    public Survey copy() {
        return new Survey(title, maxScore);
    }

    // TODO 단계 3: 복사에 쓰지 않게 된 getMaxScore를 지운다

    public void changeTitle(String title) {
        this.title = title;
    }

    public void print() {
        System.out.println(title + " (" + maxScore + "점 만점)");
    }
}