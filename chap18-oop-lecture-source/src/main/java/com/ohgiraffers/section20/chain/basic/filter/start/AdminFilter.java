package com.ohgiraffers.section20.chain.basic.filter.start;

public class AdminFilter implements Filter {

    private Filter next;

    public void setNext(Filter next) {
        this.next = next;
    }

    @Override
    public void handle(String role, String path) {
        if(path.equals("/admin") && !role.equals("ADMIN")) {
            System.out.println("거부: 관리자만 볼 수 있음");
        } else {
            next.handle(role, path);
        }
    }
}
