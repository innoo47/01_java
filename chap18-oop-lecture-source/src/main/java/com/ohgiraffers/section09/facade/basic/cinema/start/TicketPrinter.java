package com.ohgiraffers.section09.facade.basic.cinema.start;

/* 티켓을 출력한다. 상영관 번호도 찍는 새 판 메소드가 생겨서, 옛 메소드는 곧 없앤다. */
public class TicketPrinter {

    // TODO 단계 6: 쓰는 곳이 없어진 이 옛 메소드를 지운다


    /* 새 판 메소드: 이름과 상영관 번호를 받는다. 단계 5에서 쓴다. */
    public void print(String name, int hall) {
        System.out.println("티켓 출력: " + name + " (" + hall + "관)");
    }
}