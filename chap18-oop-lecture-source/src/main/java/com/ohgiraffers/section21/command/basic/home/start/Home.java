package com.ohgiraffers.section21.command.basic.home.start;

/* 집의 기기를 다루는 객체다. 명령이 실제로 부르는 객체다. 이 파일은 고치지 않는다. */
public class Home {

    public void lightOff() {
        System.out.println("조명: 꺼짐");
    }

    public void lockDoor() {
        System.out.println("현관문: 잠김");
    }
}