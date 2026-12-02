package com.ohgiraffers.section08.observer.example;

/* 알림을 직접 부르는 판: 알림 방법이 하나 늘 때마다 changeStatus 메소드를 고친다. */
public class DirectDeliveryTracker {

    public void changeStatus(String status) {
        System.out.println("메일 알림: " + status);
        System.out.println("앱 알림: " + status);
    }
}