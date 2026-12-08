package com.ohgiraffers.section26.state.basic.roombooking.start;

public class ConfirmedState implements BookingState {

    @Override
    public void confirm(RoomBooking booking) {
        System.out.println("이미 확정했다");
    }

    @Override
    public void cancel(RoomBooking booking) {
        System.out.println("확정한 예약을 취소했다");
        // TODO 단계 3: 이 줄 아래에 취소 상태(CanceledState)로 바꾸는 줄을 넣는다
        booking.setState(new CanceledState());
    }
}