package com.ohgiraffers.section26.state.basic.musicplayer.start;

public class StoppedState implements PlayerState {
    @Override
    public void press(MusicPlayer player) {
        System.out.println("재생한다");
        player.setState(new PlayingState());
    }

    @Override
    public void stop(MusicPlayer player) {
        System.out.println("이미 정지했다");

    }
}
