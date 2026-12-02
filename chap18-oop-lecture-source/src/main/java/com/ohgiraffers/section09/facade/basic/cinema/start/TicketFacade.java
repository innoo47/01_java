package com.ohgiraffers.section09.facade.basic.cinema.start;

public class TicketFacade {

    // TODO 단계 1: KioskScreen의 필드 세 줄을 복사해 넣는다
    private SeatReserver seatReserver = new SeatReserver();
    private PaymentDesk paymentDesk = new PaymentDesk();
    private TicketPrinter ticketPrinter = new TicketPrinter();

    // TODO 단계 2: 이름을 받아 좌석 예약 → 결제(12000원) → 티켓 출력 순서로 부르는 buy(String name) 메소드를 만든다
    public void buy(String name) {
        seatReserver.reserve(name);
        paymentDesk.pay(name, 12000);
        ticketPrinter.print(name, 3);

    }

    // TODO 단계 5: 티켓 출력 줄이 상영관 번호 3을 넘기게 바꾼다
}