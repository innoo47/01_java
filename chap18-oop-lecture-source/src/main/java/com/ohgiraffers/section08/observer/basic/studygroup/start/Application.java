package com.ohgiraffers.section08.observer.basic.studygroup.start;

public class Application {

    public static void main(String[] args) {

        /* 홍길동이 모임을 탈퇴했다. 탈퇴 뒤에는 홍길동에게 알림이 가지 않아야 하는데, 지금 코드는 알림이 간다. */
        StudyGroup group = new StudyGroup();
        // TODO 단계 2: 아래 줄을, 홍길동 회원을 변수 hong에 담아 등록하는 줄로 바꾼다
        Member hong = new Member("홍길동");
        group.addListener(hong);
        group.addListener(new Member("신사임당"));
        group.announce("모임 장소 변경");

        System.out.println("---- 홍길동 탈퇴 ----");
        // TODO 단계 3: 아래 줄이 변수 hong을 넘기게 바꾼다
        group.removeListener(hong);
        group.announce("다음 주 휴강");
        System.out.println("남은 회원 수: " + group.memberCount());
    }
}