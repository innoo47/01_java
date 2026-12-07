package com.ohgiraffers.section17.bridge.example;

public class Application1 {

    public static void main(String[] args) {

        /* 브리지를 쓰기 전: 리모컨 종류(기본·스마트)와 기기(TV·라디오)의 조합마다 클래스가 하나씩 있다. */
        System.out.println("기본 리모컨 · TV: " + new BasicTvRemote().on());
        System.out.println("스마트 리모컨 · TV: " + new SmartTvRemote().reserve(10));
        System.out.println("기본 리모컨 · 라디오: " + new BasicRadioRemote().on());
        System.out.println("스마트 리모컨 · 라디오: " + new SmartRadioRemote().reserve(30));
    }
}