package com.ohgiraffers.section17.bridge.example;

public class Application2 {

    public static void main(String[] args) {

        /* 브리지 패턴: 기능 쪽(리모컨)과 구현 쪽(기기)을 두 갈래로 나누고 필드로 잇는다. 조합은 객체를 만드는 줄에서 정한다. */
        System.out.println("기본 리모컨 · TV: " + new BasicRemote(new Tv()).on());
        System.out.println("스마트 리모컨 · TV: " + new SmartRemote(new Tv()).reserve(10));
        System.out.println("기본 리모컨 · 라디오: " + new BasicRemote(new Radio()).on());
        System.out.println("스마트 리모컨 · 라디오: " + new SmartRemote(new Radio()).reserve(30));
    }
}