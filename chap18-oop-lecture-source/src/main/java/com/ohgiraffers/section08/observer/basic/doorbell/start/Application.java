package com.ohgiraffers.section08.observer.basic.doorbell.start;

public class Application {

    public static void main(String[] args) {

        /* 초인종이 울리면 차임과 카메라가 알림을 받는다. 람다로 바꿀 수 있는 리스너만 람다로 바꾼다. */
        // TODO 단계 1: 두 리스너를 람다로 바꿀 수 있는지 표에 적는다
        Doorbell doorbell = new Doorbell();
        // TODO 단계 2: 람다로 바꿀 수 있는 리스너의 등록 줄을 람다로 바꾼다
        doorbell.addListener(visitor -> System.out.println("차임: 딩동, " + visitor + " 방문"));
        doorbell.addListener(new CameraListener());

        doorbell.ring("택배 기사");
        doorbell.ring("이웃");
        // TODO 단계 3: 쓰지 않게 된 리스너 클래스 파일을 지운다
    }
}