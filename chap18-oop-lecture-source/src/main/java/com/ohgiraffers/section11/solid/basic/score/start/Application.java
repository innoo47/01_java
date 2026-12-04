package com.ohgiraffers.section11.solid.basic.score.start;

public class Application {

    public static void main(String[] args) {

        /* 성적 보고서에 등급 표시를 더하려 한다. 그 전에 ScoreReport가 맡은 일을 나눈다. */
        // TODO 단계 1: 점수 배열을 받아 평균을 돌려주는 ScoreCalculator를 만든다
        // TODO 단계 2: 이름과 평균을 받아 "이름 평균: N점" 문구를 돌려주는 ReportFormatter를 만든다
        // TODO 단계 4: ReportFormatter만 고쳐 문구 끝에 등급(90점 이상 A, 그 밖 B)을 붙인다
        ScoreReport report = new ScoreReport();
        report.print("최치원", new int[]{80, 85, 90});
        report.print("홍길동", new int[]{90, 95, 91});
    }
}