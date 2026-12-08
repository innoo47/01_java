package com.ohgiraffers.section26.state.basic.musicplayer.start;

public class PlayingState implements PlayerState {
    @Override
    public void press(MusicPlayer player) {
        System.out.println("잠시 멈춘다");
        player.setState(new PausedState());
    }

    @Override
    public void stop(MusicPlayer player) {
        System.out.println("정지한다");
        player.setState(new StoppedState());

    }
}
