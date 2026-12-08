package com.ohgiraffers.section26.state.basic.roombooking.start;

public class RequestedState implements BookingState {

    @Override
    public void confirm(RoomBooking booking) {
        System.out.println("예약을 확정했다");
        booking.setState(new ConfirmedState());
    }

    @Override
    public void cancel(RoomBooking booking) {
        System.out.println("예약 요청을 취소했다");
        // TODO 단계 2: 이 줄 아래에 취소 상태(CanceledState)로 바꾸는 줄을 넣는다
        booking.setState(new CanceledState());
    }
}