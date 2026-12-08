package com.ohgiraffers.section26.state.basic.musicplayer.start;

/* 상태 인터페이스: 재생 버튼과 정지 버튼에 답한다. 이 파일은 그대로 쓴다. */
public interface PlayerState {

    void press(MusicPlayer player);

    void stop(MusicPlayer player);
}