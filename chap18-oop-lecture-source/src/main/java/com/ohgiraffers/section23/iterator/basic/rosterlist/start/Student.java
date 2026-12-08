package com.ohgiraffers.section23.iterator.basic.rosterlist.start;

public class Student {

    private String name;
    private int score;

    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String describe() {
        return name + " " + score + "점";
    }
}