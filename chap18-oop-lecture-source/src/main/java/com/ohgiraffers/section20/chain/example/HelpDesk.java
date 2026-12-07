package com.ohgiraffers.section20.chain.example;

public class HelpDesk {

    public void handle(String question, int level) {
        if (level == 1) {
            System.out.println(question + ": 챗봇이 답했다");
        } else if (level == 2) {
            System.out.println(question + ": 상담원이 답했다");
        } else {
            System.out.println(question + ": 팀장이 답했다");
        }
    }
}