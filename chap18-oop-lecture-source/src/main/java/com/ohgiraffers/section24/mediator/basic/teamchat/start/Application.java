package com.ohgiraffers.section24.mediator.basic.teamchat.start;

public class Application {

    public static void main(String[] args) {

        /* 김시습이 의상의 메시지를 받지 않게 하려고 한다. */
        TeamChat chat = new TeamChat();
        Member maeng = new Member("맹사성");
        Member uisang = new Member("의상");
        Member siseup = new Member("김시습");
        chat.join(maeng);
        chat.join(uisang);
        chat.join(siseup);
        // TODO 단계 4: 이 줄 아래에 김시습이 의상을 차단하는 줄을 넣는다
        chat.block(siseup, uisang);

        uisang.send("회의 시작해요");
        siseup.send("네");
    }
}