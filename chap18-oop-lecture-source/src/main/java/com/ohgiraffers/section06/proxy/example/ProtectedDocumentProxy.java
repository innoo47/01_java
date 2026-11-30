package com.ohgiraffers.section06.proxy.example;

/* 접근 제어 프록시: 관리자(ADMIN)만 실제 문서에 닿게 하고, 나머지는 "거부"를 돌려준다. */
public class ProtectedDocumentProxy implements Document {

    private Document target;
    private String role;

    public ProtectedDocumentProxy(Document target, String role) {
        this.target = target;
        this.role = role;
    }

    @Override
    public String read() {
        if (!role.equals("ADMIN")) {
            return "거부";
        }
        return target.read();
    }
}