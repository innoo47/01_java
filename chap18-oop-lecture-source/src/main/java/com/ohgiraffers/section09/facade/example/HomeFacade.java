package com.ohgiraffers.section09.facade.example;

/* 파사드: 여러 기기를 켜는 순서를 메소드 하나(comeHome)에 모은다. 부르는 쪽은 이 메소드 하나만 안다. */
public class HomeFacade {

    private Light light = new Light();
    private AirConditioner airConditioner = new AirConditioner();
    private MusicPlayer musicPlayer = new MusicPlayer();

    public void comeHome() {
        light.turnOn();
        airConditioner.turnOn(24);
        musicPlayer.play("저녁 음악");
        System.out.println("외출 해제 완료");
    }
}