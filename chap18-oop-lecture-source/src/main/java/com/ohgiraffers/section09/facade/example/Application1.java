package com.ohgiraffers.section09.facade.example;

public class Application1 {

    public static void main(String[] args) {

        /* 집에 들어올 때마다 실행 클래스가 기기 세 개를 차례로 켠다. 순서가 바뀌면 부르는 곳을 모두 고쳐야 한다. */
        Light light = new Light();
        AirConditioner airConditioner = new AirConditioner();
        MusicPlayer musicPlayer = new MusicPlayer();

        light.turnOn();
        airConditioner.turnOn(24);
        musicPlayer.play("저녁 음악");
        System.out.println("외출 해제 완료");
    }
}