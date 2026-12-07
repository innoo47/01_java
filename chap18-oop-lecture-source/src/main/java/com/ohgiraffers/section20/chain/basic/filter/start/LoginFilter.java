package com.ohgiraffers.section20.chain.basic.filter.start;

public class LoginFilter implements Filter {

    private Filter next;

    public void setNext(Filter next) {
        this.next = next;
    }

    @Override
    public void handle(String role, String path) {
        if(role.equals("GUEST")) {
            System.out.println("거부: 로그인 필요");
        } else {
            next.handle(role, path);
        }
    }
}
