package com.ohgiraffers.section11.solid.basic.notice.start;

import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {

        /* 회원 네 명에게 할인 안내 문자를 보낸다. Member의 두 true/false는 수신 동의, 휴면 여부다. */
        // TODO 단계 1: 회원 목록에서 받을 회원만 골라 돌려주는 TargetSelector를 만든다
        // TODO 단계 3: TargetSelector만 고쳐 휴면 회원을 받을 회원에서 뺀다
        List<Member> members = new ArrayList<>();
        members.add(new Member("홍길동", true, false));
        members.add(new Member("신사임당", false, false));
        members.add(new Member("강감찬", true, true));
        members.add(new Member("장영실", true, false));

        NoticeSender sender = new NoticeSender();
        sender.send(members, "봄 할인 안내");
    }
}