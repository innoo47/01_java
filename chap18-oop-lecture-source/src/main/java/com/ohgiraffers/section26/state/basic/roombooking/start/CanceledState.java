package com.ohgiraffers.section26.state.basic.roombooking.start;

public class CanceledState implements BookingState {
    @Override
    public void confirm(RoomBooking booking) {
        System.out.println("취소한 예약은 확정할 수 없다");
    }

    @Override
    public void cancel(RoomBooking booking) {
        System.out.println("이미 취소했다");
    }
}
