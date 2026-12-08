package com.ohgiraffers.section26.state.basic.musicplayer.start;

public class MusicPlayer {

    // TODO 단계 5: 쓰지 않게 된 mode 필드를 지운다

    // TODO 단계 1: PlayerState 필드 state와 setState(PlayerState state) 메소드를 만든다
    private PlayerState state = new StoppedState();

    public void setState(PlayerState state) {
        this.state = state;
    }

    // TODO 단계 3: 단계 1에서 만든 state 필드의 처음 값을 new StoppedState()로 둔다

    // TODO 단계 4: press와 stop의 본문을 state에게 맡기는 한 줄로 바꾼다
    public void press() {
        state.press(this);
    }

    public void stop() {
        state.stop(this);
    }
}