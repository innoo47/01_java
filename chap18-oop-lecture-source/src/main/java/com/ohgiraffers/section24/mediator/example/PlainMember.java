package com.ohgiraffers.section24.mediator.example;

import java.util.ArrayList;
import java.util.List;

/* 중재자 패턴을 쓰기 전: 사용자가 다른 사용자를 모두 목록으로 들고 직접 메시지를 보낸다. */
public class PlainMember {

    private String name;
    private List<PlainMember> friends = new ArrayList<>();

    public PlainMember(String name) {
        this.name = name;
    }

    public void addFriend(PlainMember friend) {
        friends.add(friend);
    }

    public void send(String text) {
        for (PlainMember friend : friends) {
            friend.receive(name, text);
        }
    }

    public void receive(String sender, String text) {
        System.out.println("[" + name + "] " + sender + ": " + text);
    }
}