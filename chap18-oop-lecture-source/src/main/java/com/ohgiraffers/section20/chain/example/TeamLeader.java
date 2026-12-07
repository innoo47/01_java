package com.ohgiraffers.section20.chain.example;

public class TeamLeader implements Handler {

    @Override
    public void handle(String question, int level) {
        System.out.println(question + ": 팀장이 답했다");
    }
}