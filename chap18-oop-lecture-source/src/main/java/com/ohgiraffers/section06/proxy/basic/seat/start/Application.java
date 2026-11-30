package com.ohgiraffers.section06.proxy.basic.seat.start;

public class Application {

    public static void main(String[] args) {

        /* 남은 좌석을 조회한 뒤 두 좌석을 예매하고 다시 조회한다. */
        RemoteSeatService remote = new RemoteSeatService();
        // TODO 단계 2: 변수 seats의 타입을 CachingSeatProxy로 바꾼다
        CachingSeatProxy seats = new CachingSeatProxy(remote);

        System.out.println("뮤지컬 남은 좌석: " + seats.remaining("뮤지컬"));
        remote.reserve("뮤지컬");
        remote.reserve("뮤지컬");
        System.out.println("2석 예매 후");
        // TODO 단계 3: 예매한 공연의 기억한 값을 비운다
        seats.refresh("뮤지컬");
        System.out.println("뮤지컬 남은 좌석: " + seats.remaining("뮤지컬"));
        System.out.println("원격 호출 수: " + remote.getCallCount());
    }
}