package com.ohgiraffers.section09.facade.basic.theater.start;

/* 이 파일은 고치지 않는다. */
public class SoundSystem {

    public void on(int volume) {
        System.out.println("음향 켜짐: 볼륨 " + volume);
    }

    public void off() {
        System.out.println("음향 꺼짐");
    }
}