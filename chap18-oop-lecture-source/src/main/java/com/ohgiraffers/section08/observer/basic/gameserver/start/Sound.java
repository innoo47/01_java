package com.ohgiraffers.section08.observer.basic.gameserver.start;

public class Sound implements ServerListener {

    @Override
    public void onMessage(String message) {
        System.out.println("소리 알림: " + message);
    }
}