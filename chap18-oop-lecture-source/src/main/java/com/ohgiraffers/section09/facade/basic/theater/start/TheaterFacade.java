package com.ohgiraffers.section09.facade.basic.theater.start;

public class TheaterFacade {

    // TODO 단계 1: Screen·Projector·SoundSystem 필드를 만들고 각각 new로 객체를 넣는다
    private Screen screen = new Screen();
    private Projector projector = new Projector();
    private SoundSystem soundSystem = new SoundSystem();

    // TODO 단계 2: 제목을 받아 스크린 → 프로젝터 → 음향(볼륨 15) 순서로 켜고 「영화 시작」을 출력하는 watchMovie(String title) 메소드를 만든다
    public void watchMovie(String title) {
        screen.down();
        projector.on();
        soundSystem.on(15);
        System.out.println("영화시작: " + title);
    }

    // TODO 단계 3: 음향 → 프로젝터 → 스크린 순서로 끄고 「영화 끝」을 출력하는 endMovie() 메소드를 만든다
    public void endMovie() {
        soundSystem.off();
        projector.off();
        screen.up();
        System.out.println("영화 끝");
    }

    // TODO 단계 5: watchMovie에서 프로젝터를 스크린보다 먼저 켠다
}