package com.ohgiraffers.section20.chain.basic.expense.start;

public class Application {

    public static void main(String[] args) {

        /* 결재는 팀장 → 부장 → 대표 순서로 넘어간다. */
        // TODO 단계 1: LeaderApprover와 같은 모양으로 1만 원 이하를 자동 승인하는 AutoApprover 클래스를 만든다
        LeaderApprover leader = new LeaderApprover();
        DirectorApprover director = new DirectorApprover();
        CeoApprover ceo = new CeoApprover();
        leader.setNext(director);
        // TODO 단계 2: 자동 승인을 부장과 대표 사이에 끼워 넣는다
        AutoApprover auto = new AutoApprover();
        director.setNext(ceo);
        auto.setNext(leader);

        // TODO 단계 3: 자동 승인을 맨 앞으로 옮긴다
        Approver first = auto;
        first.approve(5000);
        first.approve(80000);
        first.approve(500000);
        first.approve(3000000);
    }
}