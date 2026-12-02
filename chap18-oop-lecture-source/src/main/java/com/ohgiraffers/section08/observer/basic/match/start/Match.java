package com.ohgiraffers.section08.observer.basic.match.start;

import java.util.ArrayList;
import java.util.List;

public class Match {

    private List<GoalListener> listeners = new ArrayList<>();

    public void addListener(GoalListener listener) {
        listeners.add(listener);
    }

    public void goal(String team, String player) {
        for (GoalListener listener : listeners) {
            listener.onGoal(team, player);
        }
    }
}