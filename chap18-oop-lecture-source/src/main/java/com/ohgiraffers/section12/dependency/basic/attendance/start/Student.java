package com.ohgiraffers.section12.dependency.basic.attendance.start;

public class Student implements Named {

    // TODO 단계 2: 선언 줄에 implements Named를 붙이고, getName 위에 @Override를 단다
    private String name;
    private int score;

    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    @Override
    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }
}