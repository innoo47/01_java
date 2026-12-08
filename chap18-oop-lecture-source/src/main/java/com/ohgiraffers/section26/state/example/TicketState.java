package com.ohgiraffers.section26.state.example;

public interface TicketState {

    void pay(Ticket ticket);

    void issue(Ticket ticket);
}