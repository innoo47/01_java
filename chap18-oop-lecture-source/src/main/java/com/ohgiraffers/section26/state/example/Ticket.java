package com.ohgiraffers.section26.state.example;

/* 콘텍스트: 지금 상태 객체를 필드로 갖고, 요청을 그 상태 객체에게 맡긴다. */
public class Ticket {

    private TicketState state = new WaitingState();

    public void setState(TicketState state) {
        this.state = state;
    }

    public void pay() {
        state.pay(this);
    }

    public void issue() {
        state.issue(this);
    }
}