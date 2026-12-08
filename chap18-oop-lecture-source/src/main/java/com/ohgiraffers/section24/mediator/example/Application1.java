package com.ohgiraffers.section24.mediator.example;

public class Application1 {

    public static void main(String[] args) {

        /* 중재자 패턴을 쓰기 전: 세 사람이 서로를 하나씩 목록에 넣어야 한다(연결 6개). */
        PlainMember kimgu = new PlainMember("김구");
        PlainMember hwang = new PlainMember("이황");
        PlainMember yi = new PlainMember("이이");
        kimgu.addFriend(hwang);
        kimgu.addFriend(yi);
        hwang.addFriend(kimgu);
        hwang.addFriend(yi);
        yi.addFriend(kimgu);
        yi.addFriend(hwang);

        kimgu.send("안녕");
        hwang.send("반가워");
    }
}