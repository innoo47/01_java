package com.ohgiraffers.section08.observer.basic.gameserver.start;

public class Popup implements ServerListener {

    @Override
    public void onMessage(String message) {
        System.out.println("팝업: " + message);
    }
}