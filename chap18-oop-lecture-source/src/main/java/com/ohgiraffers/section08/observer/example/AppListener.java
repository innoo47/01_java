package com.ohgiraffers.section08.observer.example;

public class AppListener implements DeliveryListener {

    @Override
    public void onChanged(String status) {
        System.out.println("앱 알림: " + status);
    }
}