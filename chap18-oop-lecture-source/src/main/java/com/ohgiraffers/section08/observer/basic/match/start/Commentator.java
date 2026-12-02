package com.ohgiraffers.section08.observer.basic.match.start;

public class Commentator implements GoalListener {

    @Override
    public void onGoal(String team, String player) {
        System.out.println("중계: " + team + " 득점입니다");
    }
}