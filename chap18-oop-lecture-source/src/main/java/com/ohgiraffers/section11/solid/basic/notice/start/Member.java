package com.ohgiraffers.section11.solid.basic.notice.start;

/* 회원 한 명이다. 광고 문자 수신에 동의했는지, 오래 접속하지 않은 휴면 회원인지 안다. */
public class Member {

    private String name;
    private boolean agreed;
    private boolean dormant;

    public Member(String name, boolean agreed, boolean dormant) {
        this.name = name;
        this.agreed = agreed;
        this.dormant = dormant;
    }

    public String getName() {
        return name;
    }

    public boolean isAgreed() {
        return agreed;
    }

    public boolean isDormant() {
        return dormant;
    }
}