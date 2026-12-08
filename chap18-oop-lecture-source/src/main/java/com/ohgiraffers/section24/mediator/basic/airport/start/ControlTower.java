package com.ohgiraffers.section24.mediator.basic.airport.start;

/* 관제탑: 비행기를 등록한다. 착륙 허가 규칙은 이 클래스에 넣는다. */
public class ControlTower {

    private Airplane runwayUser;

    public void join(Airplane plane) {
        plane.setTower(this);
    }

    // TODO 단계 1: 활주로를 쓰는 비행기 runwayUser 필드와 requestLanding 메소드를 만든다
    public void requestLanding(Airplane plane) {
        if (runwayUser != null) {
            System.out.println("대기: " + plane.getName() + " (활주로 사용 중: " + runwayUser.getName() + ")");
            return;
        }
        runwayUser = plane;
        System.out.println("착륙: " + runwayUser.getName());
    }

}