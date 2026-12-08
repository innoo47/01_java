package com.ohgiraffers.section26.state.basic.roombooking.start;

public class Application {

    public static void main(String[] args) {

        /* 취소한 뒤에도 상태가 그대로라서, 취소한 예약이 확정된다. */
        // TODO 단계 1: BookingState를 구현하는 CanceledState 클래스를 만든다
        RoomBooking first = new RoomBooking();
        System.out.println("[예약 1]");
        first.cancel();
        first.confirm();
        // TODO 단계 4: 이 줄 아래에 예약 2(확정 → 취소 → 확정)를 넣는다
        RoomBooking second = new RoomBooking();
        System.out.println("[예약 2]");
        second.confirm();
        second.cancel();
        second.confirm();
    }
}