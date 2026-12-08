package com.ohgiraffers.section24.mediator.basic.groupchat.start;

public class Application {

    public static void main(String[] args) {

        /* 세 친구가 서로를 하나씩 목록에 넣는다. 친구가 늘면 넣는 줄이 더 늘어난다. */
        // TODO 단계 1: 친구 목록을 갖고 메시지를 대신 전하는 GroupChat 클래스를 만든다
        // TODO 단계 3: GroupChat의 join에 friend.setChat(this) 줄을 더한다
        Friend wonhyo = new Friend("원효");
        Friend hwanghui = new Friend("황희");
        Friend jeongseon = new Friend("정선");
        // TODO 단계 6: 아래 addFriend 여섯 줄을 지운다

        // TODO 단계 4: 이 줄 아래에 GroupChat을 만들고 세 친구를 join으로 넣는다
        GroupChat chat = new GroupChat();
        chat.join(wonhyo);
        chat.join(hwanghui);
        chat.join(jeongseon);

        wonhyo.send("주말에 볼까?");
        jeongseon.send("좋아");
    }
}