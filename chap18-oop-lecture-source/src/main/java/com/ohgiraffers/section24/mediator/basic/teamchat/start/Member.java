package com.ohgiraffers.section24.mediator.basic.teamchat.start;

/* 팀원: 채팅방 하나만 안다. 이 파일은 고치지 않는다. */
public class Member {

    private String name;
    private TeamChat chat;

    public Member(String name) {
        this.name = name;
    }

    public void setChat(TeamChat chat) {
        this.chat = chat;
    }

    public String getName() {
        return name;
    }

    public void send(String text) {
        chat.send(this, text);
    }

    public void receive(String sender, String text) {
        System.out.println("[" + name + "] " + sender + ": " + text);
    }
}