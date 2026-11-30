package com.ohgiraffers.section06.proxy.basic.ledger.start;

/* 동아리 회비 장부. 누가 불러도 지출을 기록한다. 이 파일은 고치지 않는다. */
public class ClubLedger implements Ledger {

    private int balance = 100000;

    @Override
    public int total() {
        return balance;
    }

    @Override
    public String spend(String item, int amount) {
        balance = balance - amount;
        return "기록: " + item + " " + amount + "원";
    }
}