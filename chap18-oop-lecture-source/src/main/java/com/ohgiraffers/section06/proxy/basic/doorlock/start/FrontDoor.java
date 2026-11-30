package com.ohgiraffers.section06.proxy.basic.doorlock.start;

/* 실제 현관문. 비밀번호를 확인하지 않고 늘 열린다. 이 파일은 고치지 않는다. */
public class FrontDoor implements Door {

    @Override
    public String open(String pin) {
        return "문 열림";
    }
}