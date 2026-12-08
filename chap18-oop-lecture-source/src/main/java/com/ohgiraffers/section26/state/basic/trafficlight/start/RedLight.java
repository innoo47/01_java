package com.ohgiraffers.section26.state.basic.trafficlight.start;

public class RedLight implements LightState {
    @Override
    public void change(TrafficLight light) {
        System.out.println("초록불로 바뀐다");
        light.setState(new GreenLight());
    }
}
