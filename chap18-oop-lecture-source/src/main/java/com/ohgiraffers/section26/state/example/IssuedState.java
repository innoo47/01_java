package com.ohgiraffers.section26.state.example;

public class IssuedState implements TicketState {

    @Override
    public void pay(Ticket ticket) {
        System.out.println("이미 결제했다");
    }

    @Override
    public void issue(Ticket ticket) {
        System.out.println("발권할 수 없다: 발권 완료");
    }
}