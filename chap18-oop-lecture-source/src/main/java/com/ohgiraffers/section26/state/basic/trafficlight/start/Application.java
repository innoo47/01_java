package com.ohgiraffers.section26.state.basic.trafficlight.start;

public class Application {

    public static void main(String[] args) {

        /* 신호 색을 글자로 두고, TrafficLight의 if 문이 다음 색을 고른다. */
        // TODO 단계 2: LightState를 구현하는 RedLight, GreenLight, YellowLight 클래스를 만든다
        TrafficLight light = new TrafficLight();
        light.change();
        light.change();
        light.change();
        light.change();
    }
}