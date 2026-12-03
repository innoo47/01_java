package com.ohgiraffers.section10.strategy.example;

/* 전략 패턴을 쓰기 전: 적립 방법을 등급 글자로 고르고, earn 안의 if로 계산한다. */
public class IfPointCard {

    private String grade;

    public IfPointCard(String grade) {
        this.grade = grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public int earn(int amount) {
        if (grade.equals("VIP")) {
            return amount * 3 / 100;
        } else {
            return amount * 1 / 100;
        }
    }
}