package com.ohgiraffers.section26.state.basic.trafficlight.start;

/* 상태 인터페이스: 신호를 바꾸라는 요청에 답한다. 이 파일은 그대로 쓴다. */
public interface LightState {

    void change(TrafficLight light);
}