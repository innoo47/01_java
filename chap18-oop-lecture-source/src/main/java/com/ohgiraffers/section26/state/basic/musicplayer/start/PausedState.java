package com.ohgiraffers.section26.state.basic.musicplayer.start;

public class PausedState implements PlayerState {
    @Override
    public void press(MusicPlayer player) {
        System.out.println("이어서 재생한다");
        player.setState(new PlayingState());
    }

    @Override
    public void stop(MusicPlayer player) {
        System.out.println("정지한다");
        player.setState(new StoppedState());

    }
}
