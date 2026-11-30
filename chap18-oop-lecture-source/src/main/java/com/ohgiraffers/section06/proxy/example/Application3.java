package com.ohgiraffers.section06.proxy.example;

public class Application3 {

    public static void main(String[] args) {

        /* 접근 제어 프록시: 같은 문서를 관리자와 직원이 각자의 프록시로 연다. */
        Document document = new SharedDocument("12월 할인 계획");
        Document adminView = new ProtectedDocumentProxy(document, "ADMIN");
        Document staffView = new ProtectedDocumentProxy(document, "STAFF");

        System.out.println("관리자 열람: " + adminView.read());
        System.out.println("직원 열람: " + staffView.read());
    }
}