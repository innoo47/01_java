package com.ohgiraffers.section24.mediator.example;

import java.util.ArrayList;
import java.util.List;

/* 중재자: 사용자 목록을 갖고, 한 사람이 보낸 메시지를 나머지 사람에게 전한다. */
public class ChatRoom {

    private List<Member> members = new ArrayList<>();

    public void join(Member member) {
        members.add(member);
        member.setRoom(this);
    }

    public void send(Member sender, String text) {
        for (Member member : members) {
            if (member != sender) {
                member.receive(sender.getName(), text);
            }
        }
    }
}