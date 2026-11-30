package com.ohgiraffers.section06.proxy.basic.ledger.start;

public interface Ledger {

    /* 남은 회비를 돌려준다. */
    int total();

    /* 지출을 기록하고 결과 글자를 돌려준다. */
    String spend(String item, int amount);
}