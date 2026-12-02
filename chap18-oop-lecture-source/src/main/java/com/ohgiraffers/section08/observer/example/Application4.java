package com.ohgiraffers.section08.observer.example;

public class Application4 {

    public static void main(String[] args) {

        /* 등록을 해제하려면 등록한 그 객체를 가리키는 변수가 있어야 한다. 해제한 뒤에는 알림을 받지 않는다. */
        DeliveryTracker tracker = new DeliveryTracker();
        EmailListener email = new EmailListener();
        tracker.addListener(email);
        tracker.addListener(new AppListener());
        tracker.changeStatus("배송 출발");

        tracker.removeListener(email);
        tracker.changeStatus("배송 완료");
        System.out.println("해제 뒤 알림 수: " + tracker.listenerCount());
    }
}