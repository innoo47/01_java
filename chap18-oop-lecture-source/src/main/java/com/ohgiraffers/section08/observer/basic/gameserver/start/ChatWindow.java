package com.ohgiraffers.section08.observer.basic.gameserver.start;

public class ChatWindow implements ServerListener {

    @Override
    public void onMessage(String message) {
        System.out.println("채팅창: " + message);
    }
}