package com.ohgiraffers.section26.state.example;

public class Application2 {

    public static void main(String[] args) {

        /* 상태 패턴: Ticket은 요청을 지금 상태 객체에게 맡기고, 상태 객체가 다음 상태를 정한다. */
        Ticket ticket = new Ticket();
        ticket.issue();
        ticket.pay();
        ticket.pay();
        ticket.issue();
        ticket.issue();
    }
}