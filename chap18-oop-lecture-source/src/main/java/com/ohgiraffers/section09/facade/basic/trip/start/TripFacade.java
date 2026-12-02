package com.ohgiraffers.section09.facade.basic.trip.start;

public class TripFacade {

    // TODO 단계 1: FlightBooking·HotelBooking·CarRental 필드를 만들고 각각 new로 객체를 넣는다
    private FlightBooking flight =  new FlightBooking();
    private HotelBooking hotel = new HotelBooking();
    private CarRental car = new CarRental();
    Insurance insurance = new Insurance();

    // TODO 단계 2: 이름을 받아 항공권 → 호텔 → 렌터카 순서로 예약하는 book(String name) 메소드를 만든다
    public void book(String name) {
        flight.book(name);
        hotel.book(name);
        car.book(name);
        insurance.join(name);
    }


    // TODO 단계 4: Insurance 필드를 만들고, book에서 렌터카 다음에 보험 가입(join)을 부른다
}