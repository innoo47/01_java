package com.ohgiraffers.section26.state.example;

public class Application1 {

    public static void main(String[] args) {

        /* 상태 패턴을 쓰기 전: 결제 전 발권, 두 번 결제, 두 번 발권을 차례로 요청한다. */
        PlainTicket ticket = new PlainTicket();
        ticket.issue();
        ticket.pay();
        ticket.pay();
        ticket.issue();
        ticket.issue();
    }
}