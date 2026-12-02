package com.ohgiraffers.section08.observer.example;

/* 알림 서버에 문제가 생긴 상황을 흉내 낸다. 알림을 받으면 예외를 던진다. */
public class FailingListener implements DeliveryListener {

    @Override
    public void onChanged(String status) {
        throw new IllegalStateException("알림 서버 오류");
    }
}