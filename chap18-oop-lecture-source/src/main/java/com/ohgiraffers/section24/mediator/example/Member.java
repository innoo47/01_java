package com.ohgiraffers.section24.mediator.example;

/* 동료: 다른 사용자를 모르고, 채팅방 하나만 안다. */
public class Member {

    private String name;
    private ChatRoom room;

    public Member(String name) {
        this.name = name;
    }

    public void setRoom(ChatRoom room) {
        this.room = room;
    }

    public String getName() {
        return name;
    }

    public void send(String text) {
        room.send(this, text);
    }

    public void receive(String sender, String text) {
        System.out.println("[" + name + "] " + sender + ": " + text);
    }
}