package com.ohgiraffers.section11.solid.basic.score.start;

public class ScoreCalculator {

    public int average(int[] scores) {
        int sum = 0;
        for (int score : scores) {
            sum = sum + score;
        }
        int average = sum / scores.length;
        return average;
    }

}
