package com.ohgiraffers.section08.observer.basic.match.start;

public class Scoreboard implements GoalListener {

    @Override
    public void onGoal(String team, String player) {
        System.out.println("전광판: " + team + " 골 (" +  player + ")");
    }
}