package com.ohgiraffers.section08.observer.basic.match.start;

public class Application {

    public static void main(String[] args) {

        /* 전광판에 골을 넣은 선수 이름도 보여 주려 한다. 경기(주체)가 리스너에게 넘기는 값이 하나 늘어난다. */
        // TODO 단계 1: 고치기 전에, 고쳐야 할 파일을 표에 예측해 적는다
        Match match = new Match();
        match.addListener(new Scoreboard());
        match.addListener(new Commentator());

        // TODO 단계 2: 아래 두 줄에 골을 넣은 선수 이름(홍길동, 신사임당)을 넘긴다
        match.goal("서울", "홍길동");
        match.goal("부산", "신사임당");
    }
}