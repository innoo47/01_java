package com.ohgiraffers.section20.chain.example;

public class Counselor implements Handler {

    private Handler next;

    public void setNext(Handler next) {
        this.next = next;
    }

    @Override
    public void handle(String question, int level) {
        if (level == 2) {
            System.out.println(question + ": 상담원이 답했다");
        } else {
            next.handle(question, level);
        }
    }
}