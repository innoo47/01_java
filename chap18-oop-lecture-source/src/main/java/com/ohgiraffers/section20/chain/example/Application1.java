package com.ohgiraffers.section20.chain.example;

public class Application1 {

    public static void main(String[] args) {

        HelpDesk desk = new HelpDesk();

        desk.handle("배송 조회", 1);
        desk.handle("환불 요청", 2);
        desk.handle("결제 오류", 3);
    }
}