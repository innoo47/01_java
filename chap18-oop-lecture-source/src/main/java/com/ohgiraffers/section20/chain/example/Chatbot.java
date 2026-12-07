package com.ohgiraffers.section20.chain.example;

public class Chatbot implements Handler {

    private Handler next;

    public void setNext(Handler next) {
        this.next = next;
    }

    @Override
    public void handle(String question, int level) {
        if (level == 1) {
            System.out.println(question + ": 챗봇이 답했다");
        } else {
            next.handle(question, level);
        }
    }
}