package com.ohgiraffers.section24.mediator.basic.teamchat.start;

import java.util.ArrayList;
import java.util.List;

/* 중재자: 팀원 목록을 갖고 메시지를 전한다. */
public class TeamChat {

    private List<Member> members = new ArrayList<>();
    private List<String> blocks = new ArrayList<>();

    public void join(Member member) {
        members.add(member);
        member.setChat(this);
    }

    // TODO 단계 1: 차단 목록 blocks와 block(Member member, Member target) 메소드를 만든다
    public void block(Member member, Member target) {
        blocks.add(member.getName() + ">" + target.getName());
        System.out.println("차단: " + member.getName() + "->" + target.getName());
    }

    // TODO 단계 2: 받는 사람이 보낸 사람을 차단했는지 묻는 isBlocked(Member receiver, Member sender) 메소드를 만든다
    private boolean isBlocked(Member receiver, Member sender) {
        return blocks.contains(receiver.getName() + ">" + sender.getName());
    }

    public void send(Member sender, String text) {
        for (Member member : members) {
            // TODO 단계 3: 이 if 조건에 「받는 사람이 보낸 사람을 차단하지 않았다」를 더한다
            if (member != sender && !isBlocked(member, sender)) {
                member.receive(sender.getName(), text);
            }
        }
    }
}