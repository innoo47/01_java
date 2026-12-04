package com.ohgiraffers.section12.dependency.basic.recorder.start;

public class VoiceRecorder implements Playable, Recordable {

    // TODO 단계 3: implements 뒤를 Playable, Recordable로 바꾼다(이어서 Application도 고친다)
    @Override
    public void play(String title) {
        System.out.println("녹음기 재생: " + title);
    }

    @Override
    public void record(String title, String format) {
        System.out.println("녹음기 녹음: " + title + "." + format);
    }
}