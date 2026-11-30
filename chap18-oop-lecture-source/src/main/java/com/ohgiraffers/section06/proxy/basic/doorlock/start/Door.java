package com.ohgiraffers.section06.proxy.basic.doorlock.start;

public interface Door {

    /* 비밀번호를 받아 문을 연 결과를 돌려준다. */
    String open(String pin);
}