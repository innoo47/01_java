package com.ohgiraffers.section08.observer.example;

public class Application1 {

    public static void main(String[] args) {

        /* 직접 호출: 배송 추적기가 알림 방법을 모두 알고 있다. */
        DirectDeliveryTracker tracker = new DirectDeliveryTracker();
        tracker.changeStatus("배송 출발");
    }
}