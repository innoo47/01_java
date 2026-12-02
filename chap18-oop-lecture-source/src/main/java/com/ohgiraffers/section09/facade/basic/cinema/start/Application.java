package com.ohgiraffers.section09.facade.basic.cinema.start;

public class Application {

    public static void main(String[] args) {

        /* 표를 파는 곳이 무인 발권기와 매표소 두 곳이다. 이 파일은 고치지 않는다. */
        KioskScreen kiosk = new KioskScreen();
        CounterScreen counter = new CounterScreen();

        kiosk.sell("홍길동");
        counter.sell("이순신");
    }
}