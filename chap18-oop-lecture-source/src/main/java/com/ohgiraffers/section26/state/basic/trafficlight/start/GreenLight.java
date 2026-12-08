package com.ohgiraffers.section26.state.basic.trafficlight.start;

public class GreenLight implements LightState {
    @Override
    public void change(TrafficLight light) {
        System.out.println("노란불로 바뀐다");
        light.setState(new YellowLight());
    }
}
