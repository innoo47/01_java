package com.ohgiraffers.section26.state.example;

public class WaitingState implements TicketState {

    @Override
    public void pay(Ticket ticket) {
        System.out.println("결제했다");
        ticket.setState(new PaidState());
    }

    @Override
    public void issue(Ticket ticket) {
        System.out.println("발권할 수 없다: 결제 대기");
    }
}