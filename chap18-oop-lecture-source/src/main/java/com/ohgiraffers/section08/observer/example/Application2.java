package com.ohgiraffers.section08.observer.example;

public class Application2 {

    public static void main(String[] args) {

        /*
         * 옵저버 패턴
         *     상태가 바뀌는 객체(주체)에 관심 있는 객체(리스너)를 등록해 두고, 상태가 바뀌면 등록된 객체에 알린다.
         *     주체는 리스너 인터페이스만 알고, 어떤 알림이 몇 개 등록됐는지는 모른다.
         * */
        DeliveryTracker tracker = new DeliveryTracker();
        tracker.addListener(new EmailListener());
        tracker.addListener(new AppListener());

        tracker.changeStatus("배송 출발");
    }
}