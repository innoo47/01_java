package com.ohgiraffers.section17.bridge.basic.speaker.start;

public class Application {

    public static void main(String[] args) {

        // TODO 단계 1: 같은 패키지에 Device를 구현하고 turnOn()이 "스피커 켜기"를 돌려주는 Speaker 클래스를 만든다
        System.out.println("기본 리모컨 · TV: " + new BasicRemote(new Tv()).on());
        System.out.println("스마트 리모컨 · TV: " + new SmartRemote(new Tv()).reserve(10));
        System.out.println("기본 리모컨 · 라디오: " + new BasicRemote(new Radio()).on());
        System.out.println("스마트 리모컨 · 라디오: " + new SmartRemote(new Radio()).reserve(30));
        // TODO 단계 2: 이 줄 아래에 기본 리모컨으로 스피커를 켜는 줄과 스마트 리모컨으로 스피커를 예약하는 줄을 넣는다
        System.out.println("기본 리모컨 스피커: " + new BasicRemote(new Speaker()).on());
        System.out.println("스마트 리모컨 스피커: " + new SmartRemote(new Speaker()).reserve(20));
    }
}