package com.ohgiraffers.section12.dependency.basic.recorder.start;

public class Application {

    public static void main(String[] args) {

        /* 녹음기와 라디오가 큰 인터페이스 MediaDevice를 함께 구현한다. */
        // TODO 단계 1: play 하나를 가진 Playable, record 하나를 가진 Recordable 인터페이스를 만든다
        // TODO 단계 4: 쓰지 않게 된 MediaDevice.java를 지운다
        // TODO 단계 5: record가 파일 형식(예: "mp3")도 받게 바꾼다
        VoiceRecorder recorder = new VoiceRecorder();
        Playable radio = new Radio();

        recorder.play("아침 뉴스");
        recorder.record("회의", "mp3");
        radio.play("아침 뉴스");
    }
}