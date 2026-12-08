package com.ohgiraffers.section24.mediator.basic.groupchat.start;

import java.util.ArrayList;
import java.util.List;

public class Friend {

    private String name;
    // TODO 단계 7: 쓰지 않게 된 friends 목록과 addFriend 메소드를 지운다

    // TODO 단계 2: GroupChat 필드 chat과 setChat(GroupChat chat) 메소드를 만든다
    private GroupChat chat;

    public void setChat(GroupChat chat) {
        this.chat = chat;
    }

    public Friend(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // TODO 단계 5: send의 본문을 chat.send(this, text) 한 줄로 바꾼다
    public void send(String text) {
        chat.send(this, text);
    }

    public void receive(String sender, String text) {
        System.out.println("[" + name + "] " + sender + ": " + text);
    }
}