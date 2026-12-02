package com.ohgiraffers.section08.observer.basic.building.start;

public class Application {

    public static void main(String[] args) {

        /* 관리실은 방송할 때마다 고장 난 스피커가 몇 개인지 알고 싶다. 실패 수는 알림을 보내는 Building이 센다. */
        Building building = new Building();
        building.addListener(new Speaker("1층"));
        building.addListener(new BrokenSpeaker("2층"));
        building.addListener(new Speaker("3층"));
        building.addListener(new BrokenSpeaker("4층"));
        building.addListener(new Speaker("5층"));
        building.announce("엘리베이터 점검");
    }
}