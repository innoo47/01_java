package com.ohgiraffers.section08.observer.example;

public class Application5 {

    public static void main(String[] args) {

        /* 첫 리스너가 예외를 던지면 DeliveryTracker는 뒤 리스너를 부르지 못한다. */
        DeliveryTracker tracker = new DeliveryTracker();
        tracker.addListener(new FailingListener());
        tracker.addListener(new AppListener());
        try {
            tracker.changeStatus("배송 출발");
        } catch (IllegalStateException e) {
            System.out.println("알림 중단: " + e.getMessage());
        }

        /* SafeDeliveryTracker는 리스너마다 예외를 잡으므로 뒤 리스너까지 알린다. */
        SafeDeliveryTracker safeTracker = new SafeDeliveryTracker();
        safeTracker.addListener(new FailingListener());
        safeTracker.addListener(new AppListener());
        safeTracker.changeStatus("배송 출발");
    }
}