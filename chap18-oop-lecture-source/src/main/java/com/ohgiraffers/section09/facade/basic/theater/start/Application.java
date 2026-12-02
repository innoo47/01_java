package com.ohgiraffers.section09.facade.basic.theater.start;

public class Application {

    public static void main(String[] args) {

        /* 영화를 볼 때 실행 클래스가 기기 세 개를 켜고 끄는 순서를 모두 안다. */

        // TODO 단계 4: 위 세 줄과 아래 여덟 줄을 TheaterFacade 객체 하나와 입구 메소드 호출 두 줄로 바꾼다
       TheaterFacade theater = new TheaterFacade();
       theater.watchMovie("우주 여행");
       theater.endMovie();
    }
}