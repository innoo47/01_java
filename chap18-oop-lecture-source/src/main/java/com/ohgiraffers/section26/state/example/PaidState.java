package com.ohgiraffers.section26.state.example;

public class PaidState implements TicketState {

    @Override
    public void pay(Ticket ticket) {
        System.out.println("이미 결제했다");
    }

    @Override
    public void issue(Ticket ticket) {
        System.out.println("발권했다");
        ticket.setState(new IssuedState());
    }
}