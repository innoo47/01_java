package com.ohgiraffers.section26.state.basic.trafficlight.start;

public class YellowLight implements LightState {
    @Override
    public void change(TrafficLight light) {
        System.out.println("빨간불로 바뀐다");
        light.setState(new RedLight());
    }
}
