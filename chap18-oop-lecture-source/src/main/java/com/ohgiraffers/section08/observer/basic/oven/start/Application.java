package com.ohgiraffers.section08.observer.basic.oven.start;

public class Application {

    public static void main(String[] args) {

        /* 오븐 요리가 끝나면 화면과 휴대폰에 알린다. 리스너 클래스는 만들지 않고 람다로 등록한다. */
        Oven oven = new Oven();
        // TODO 단계 1: "화면: " + dish + " 완성"을 출력하는 람다 리스너를 등록한다
        oven.addListener(dish -> System.out.println("화면: " + dish + " 완성"));
        // TODO 단계 2: "휴대폰: " + dish + " 꺼낼 시간"을 출력하는 람다 리스너를 등록한다
        oven.addListener(dish -> {
            System.out.println("휴대폰: " + dish + " 꺼낼시간");
        });
        oven.finish("피자");
        // TODO 단계 3: "그라탕"을 한 번 더 굽는다
        oven.finish("그라탕");
    }
}