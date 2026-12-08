package com.ohgiraffers.section26.state.basic.roombooking.start;

/* 상태 인터페이스: 확정 요청과 취소 요청에 답한다. 이 파일은 고치지 않는다. */
public interface BookingState {

    void confirm(RoomBooking booking);

    void cancel(RoomBooking booking);
}