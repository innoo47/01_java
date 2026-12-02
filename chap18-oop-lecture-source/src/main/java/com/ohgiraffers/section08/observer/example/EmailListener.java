package com.ohgiraffers.section08.observer.example;

public class EmailListener implements DeliveryListener {

    @Override
    public void onChanged(String status) {
        System.out.println("메일 알림: " + status);
    }
}