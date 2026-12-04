package com.ohgiraffers.section12.dependency.basic.point.start;

/* 적립률 1%가 클래스 안에 적혀 있다. 적립률이 다른 서비스를 만들 수 없다. */
public class PointService {

    // TODO 단계 4: 필드의 "= 1"을 지운다
    private int rate;

    // TODO 단계 1: 적립률(%)을 받아 rate에 넣는 생성자 PointService(int rate)를 더 만든다

    public PointService(int rate) {
        this.rate = rate;
    }

    // TODO 단계 3: 이제 쓰지 않는 이 빈 생성자를 지운다


    public void earn(String name, int amount) {
        System.out.println(name + " 적립: " + amount * rate / 100);
    }
}