package com.ohgiraffers.section12.dependency.basic.recorder.start;

/* 라디오는 녹음하지 않지만 MediaDevice를 구현하려고 record()까지 만들었다. */
public class Radio implements Playable {

    // TODO 단계 2: implements 뒤를 Playable로 바꾸고 record()를 지운다(이어서 Application도 고친다)
    @Override
    public void play(String title) {
        System.out.println("라디오 재생: " + title);
    }


}