package com.ohgiraffers.section20.chain.basic.filter.start;

public class Application {

    public static void main(String[] args) {

        /* 지금은 요청이 기록 필터 하나만 거쳐 화면으로 간다. 로그인하지 않은 손님(GUEST)도 관리자 화면(/admin)도 그대로 본다. */
        // TODO 단계 1: LogFilter와 같은 모양으로 손님(GUEST)을 막는 LoginFilter 클래스를 만든다
        // TODO 단계 2: 관리자가 아닌 /admin 요청을 막는 AdminFilter 클래스를 만든다
        LogFilter log = new LogFilter();
        PageView page = new PageView();
        log.setNext(page);

        // TODO 단계 3: 로그인 필터 → 관리자 필터 → 기록 필터 → 화면 순서로 잇고, 첫 객체를 로그인 필터로 바꾼다
        LoginFilter login = new LoginFilter();
        AdminFilter admin = new AdminFilter();
        login.setNext(admin);
        admin.setNext(log);
        Filter first = login;

        System.out.println("[요청 1] GUEST /home");
        first.handle("GUEST", "/home");
        System.out.println("[요청 2] MEMBER /home");
        first.handle("MEMBER", "/home");
        System.out.println("[요청 3] MEMBER /admin");
        first.handle("MEMBER", "/admin");
        System.out.println("[요청 4] ADMIN /admin");
        first.handle("ADMIN", "/admin");
    }
}