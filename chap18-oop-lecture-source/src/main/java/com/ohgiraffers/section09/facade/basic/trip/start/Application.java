package com.ohgiraffers.section09.facade.basic.trip.start;

public class Application {

    public static void main(String[] args) {

        /* 여행 예약 하나에 예약 세 단계를 실행 클래스가 직접 부른다. 고객이 둘이라 같은 세 줄이 두 번 나온다. */


        // TODO 단계 3: 위 세 줄과 아래 여섯 줄을 TripFacade 객체 하나와 book 호출 두 줄로 바꾼다
        TripFacade trip = new TripFacade();
        trip.book("유관순");
        trip.book("홍길동");
    }
}