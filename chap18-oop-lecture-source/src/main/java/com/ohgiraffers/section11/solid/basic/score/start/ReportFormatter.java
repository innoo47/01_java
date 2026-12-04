package com.ohgiraffers.section11.solid.basic.score.start;

public class ReportFormatter {

    String grade = "B";

    public String format(String name, int average) {
        if (average >= 90) {
            grade = "A";
        }
        return name + " 평균: " + average + "점" + "(" + grade + ")";
    }

}
