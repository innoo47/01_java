package com.ohgiraffers.section20.chain.basic.filter.start;

/* 요청을 기록하고 다음 객체에게 넘긴다. 막지 않는다. 이 파일은 고치지 않는다. */
public class LogFilter implements Filter {

    private Filter next;

    public void setNext(Filter next) {
        this.next = next;
    }

    @Override
    public void handle(String role, String path) {
        System.out.println("기록: " + role + " " + path);
        next.handle(role, path);
    }
}