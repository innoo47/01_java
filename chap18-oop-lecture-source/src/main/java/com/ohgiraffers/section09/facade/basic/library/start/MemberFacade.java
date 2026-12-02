package com.ohgiraffers.section09.facade.basic.library.start;

/* 회원 가입 절차를 맡을 새 파사드다. 회원 가입에 쓰는 필드 두 줄은 미리 넣어 두었다. */
public class MemberFacade {

    private MemberRegistry memberRegistry = new MemberRegistry();
    private CardIssuer cardIssuer = new CardIssuer();
    // TODO 단계 5: 이 자리에 WelcomeMessenger 필드 welcomeMessenger를 만든다
    private WelcomeMessenger welcomeMessenger = new WelcomeMessenger();

    // TODO 단계 1: LibraryFacade의 joinMember와 같은 일을 하는 join(String name) 메소드를 만든다
    public void join(String name) {
        memberRegistry.register(name);
        cardIssuer.issue(name);
        welcomeMessenger.send(name);
    }

    // TODO 단계 6: join에서 회원증 발급 다음 줄에 환영 문자(welcomeMessenger.send)를 부른다
}