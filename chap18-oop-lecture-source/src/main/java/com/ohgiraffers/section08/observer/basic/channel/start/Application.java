package com.ohgiraffers.section08.observer.basic.channel.start;

public class Application {

    public static void main(String[] args) {

        /* 새 영상이 올라오면 「나중에 볼 영상」 목록도 알림을 받게 한다. Channel은 고치지 않는다. */
        // TODO 단계 1: UploadListener를 구현하고 "나중에 볼 영상에 추가: " + title을 출력하는 WatchLater를 만든다
        Channel channel = new Channel();
        channel.addListener(new PhoneAlert());
        channel.addListener(new EmailAlert());
        // TODO 단계 2: WatchLater 객체를 등록한다
        channel.addListener(new WatchLater());

        channel.upload("자바 첫걸음");
        // TODO 단계 3: 영상 "객체 이야기"를 하나 더 올린다
        channel.upload("객체 이야기");
    }
}