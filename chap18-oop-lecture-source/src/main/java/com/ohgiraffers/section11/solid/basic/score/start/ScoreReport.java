package com.ohgiraffers.section11.solid.basic.score.start;

/* 평균 계산, 문구 만들기, 출력을 이 클래스 하나가 다 한다. */
public class ScoreReport {

    private ScoreCalculator calculator = new ScoreCalculator();
    private ReportFormatter formatter = new ReportFormatter();

    public void print(String name, int[] scores) {
        // TODO 단계 3: 아래 계산과 문구 만들기를 ScoreCalculator와 ReportFormatter에게 맡기고, 여기서는 출력만 한다
        int average = calculator.average(scores);
        System.out.println(formatter.format(name, average));
    }
}