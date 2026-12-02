package com.ohgiraffers.section09.facade.basic.cinema.start;

/* 매표소 화면이다. 무인 발권기와 같은 세 단계를 여기서도 직접 부른다. */
public class CounterScreen {

    // TODO 단계 4: 아래 필드 세 줄을 TicketFacade 필드 한 줄로 바꾼다
    TicketFacade ticketFacade = new TicketFacade();

    public void sell(String name) {
        System.out.println("[매표소]");
        // TODO 단계 4: 아래 세 줄을 ticketFacade.buy(name); 한 줄로 바꾼다
        ticketFacade.buy(name);
    }
}