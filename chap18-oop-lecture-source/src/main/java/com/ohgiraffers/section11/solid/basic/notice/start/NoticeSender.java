package com.ohgiraffers.section11.solid.basic.notice.start;

import java.util.List;

/* 받을 회원을 고르는 일과 문자를 보내는 일을 이 클래스 하나가 다 한다. */
public class NoticeSender {

    private TargetSelector selector = new  TargetSelector();

    public void send(List<Member> members, String text) {
        // TODO 단계 2: 아래 회원 고르기 여섯 줄 대신 TargetSelector의 select를 부른다
        List<Member> targets = selector.selcet(members);
        for (Member target : targets) {
            System.out.println("문자 발송: " + target.getName() + "님, " + text);
        }
        System.out.println("발송 대상: " + targets.size() + "명");
    }
}