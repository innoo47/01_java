package com.ohgiraffers.section09.facade.basic.cinema.start;

/* 무인 발권기 화면이다. 표를 팔 때 예약 → 결제 → 출력을 직접 부른다. */
public class KioskScreen {

    // TODO 단계 3: 아래 필드 세 줄을 TicketFacade 필드 한 줄로 바꾼다
    TicketFacade ticketFacade = new TicketFacade();

    public void sell(String name) {
        System.out.println("[무인 발권기]");
        // TODO 단계 3: 아래 세 줄을 ticketFacade.buy(name); 한 줄로 바꾼다
        ticketFacade.buy(name);
    }
}