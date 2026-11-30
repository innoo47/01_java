package com.ohgiraffers.section06.proxy.basic.ledger.start;

public class Application {

    public static void main(String[] args) {

        /* 회원과 총무가 같은 장부를 쓴다. 지출 기록은 총무만 해야 한다. */
        Ledger ledger = new ClubLedger();
        // TODO 단계 2: 회원용은 new TreasurerOnlyProxy(ledger, "회원")으로 바꾼다
        Ledger memberView = new TreasurerOnlyProxy(ledger, "회원");
        // TODO 단계 3: 총무용은 new TreasurerOnlyProxy(ledger, "총무")로 바꾼다
        Ledger treasurerView = new TreasurerOnlyProxy(ledger, "총무");

        System.out.println("회원 잔액 조회: " + memberView.total());
        System.out.println("회원 지출 기록: " + memberView.spend("간식", 20000));
        System.out.println("총무 지출 기록: " + treasurerView.spend("대관료", 50000));
        System.out.println("남은 회비: " + ledger.total());
    }
}