package com.ohgiraffers.section08.observer.basic.news.start;

/* 이 클래스는 고치지 않는다. 푸시 알림 서버에 문제가 생긴 상황을 흉내 낸다. 알림을 받으면 예외를 던진다. */
public class PushListener implements NewsListener {

    @Override
    public void onPublish(String headline) {
        throw new IllegalStateException("푸시 서버 오류");
    }
}