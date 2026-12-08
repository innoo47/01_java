package com.ohgiraffers.section26.state.basic.roombooking.start;

/* 콘텍스트: 요청을 지금 상태 객체에게 맡긴다. 이 파일은 고치지 않는다. */
public class RoomBooking {

    private BookingState state = new RequestedState();

    public void setState(BookingState state) {
        this.state = state;
    }

    public void confirm() {
        state.confirm(this);
    }

    public void cancel() {
        state.cancel(this);
    }
}