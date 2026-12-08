package com.ohgiraffers.section26.state.basic.musicplayer.start;

public class Application {

    public static void main(String[] args) {

        /* 버튼 두 개가 모두 mode 글자를 보고 if 문으로 행동을 고른다. */
        // TODO 단계 2: PlayerState를 구현하는 StoppedState, PlayingState, PausedState 클래스를 만든다
        MusicPlayer player = new MusicPlayer();
        player.press();
        player.press();
        player.press();
        player.stop();
        player.stop();
        player.press();
    }
}