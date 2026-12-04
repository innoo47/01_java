package com.ohgiraffers.section12.dependency.basic.point.start;

public class Application {

    public static void main(String[] args) {

        /* 조립 코드에서 매장 적립 서비스를 만든다. 온라인 몰은 적립률 2%를 쓰기로 했다. */
        // TODO 단계 2: 아래 new PointService()를 new PointService(1)로 바꾼다
        // TODO 단계 5: 적립률 2%인 onlinePoint를 조립 코드에 더 만든다
        // TODO 단계 6: onlinePoint로 신사임당의 50000원 주문에 적립한다
        PointService storePoint = new PointService(1);
        PointService onlinePoint = new PointService(2);
        System.out.println("조립 완료");

        storePoint.earn("홍길동", 50000);
        onlinePoint.earn("신사임당", 50000);
    }
}