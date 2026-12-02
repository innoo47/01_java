package com.ohgiraffers.section08.observer.basic.gameserver.start;

public class Application {

    public static void main(String[] args) {

        /* 사용자가 팝업 알림을 껐다가 다시 켠다. 다시 켠 뒤에는 알림을 받는 순서가 어떻게 되는지 본다. */
        GameServer server = new GameServer();
        // TODO 단계 1: 아래 줄을, 팝업 객체를 변수 popup에 담아 등록하는 줄로 바꾼다
        Popup popup = new Popup();
        server.addListener(popup);
        server.addListener(new ChatWindow());
        server.addListener(new Sound());
        server.broadcast("점검 안내");

        // TODO 단계 2: 팝업 알림을 끈다(popup 해제)
        server.removeListener(popup);
        server.broadcast("이벤트 시작");

        // TODO 단계 3: 팝업 알림을 다시 켠다(popup 다시 등록)
        server.addListener(popup);
        server.broadcast("보상 지급");
    }
}