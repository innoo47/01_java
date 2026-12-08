package com.ohgiraffers.section26.state.basic.trafficlight.start;

public class TrafficLight {

    // TODO 단계 5: 쓰지 않게 된 color 필드를 지운다

    // TODO 단계 1: LightState 필드 state와 setState(LightState state) 메소드를 만든다
    private LightState state = new RedLight();

    public void setState(LightState state) {
        this.state = state;
    }

    // TODO 단계 3: 단계 1에서 만든 state 필드의 처음 값을 new RedLight()로 둔다

    // TODO 단계 4: change의 본문을 state.change(this) 한 줄로 바꾼다
    public void change() {
        state.change(this);
    }
}