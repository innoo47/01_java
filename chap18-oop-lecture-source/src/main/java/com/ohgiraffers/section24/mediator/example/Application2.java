package com.ohgiraffers.section24.mediator.example;

public class Application2 {

    public static void main(String[] args) {

        /* 중재자 패턴: 세 사람은 채팅방에 한 번씩만 들어가고(연결 3개), 메시지는 채팅방이 전한다. */
        ChatRoom room = new ChatRoom();
        Member kimgu = new Member("김구");
        Member hwang = new Member("이황");
        Member yi = new Member("이이");
        room.join(kimgu);
        room.join(hwang);
        room.join(yi);

        kimgu.send("안녕");
        hwang.send("반가워");
    }
}