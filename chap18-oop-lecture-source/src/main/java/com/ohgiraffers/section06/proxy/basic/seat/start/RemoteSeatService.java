package com.ohgiraffers.section06.proxy.basic.seat.start;

/* 다른 서버의 예매 시스템이라고 가정한다. 조회할 때마다 원격 호출 수가 늘어난다. 이 파일은 고치지 않는다. */
public class RemoteSeatService implements SeatService {

    private int musical = 10;
    private int callCount = 0;

    @Override
    public int remaining(String show) {
        callCount++;
        if (show.equals("뮤지컬")) {
            return musical;
        }
        return 0;
    }

    /* 좌석 하나를 예매한다. 남은 좌석이 하나 줄어든다. */
    public void reserve(String show) {
        if (show.equals("뮤지컬")) {
            musical = musical - 1;
        }
    }

    public int getCallCount() {
        return callCount;
    }
}