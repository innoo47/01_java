package com.ohgiraffers.section10.strategy.basic.route.start;

public class Application {

    public static void main(String[] args) {

        /* 이동 수단을 문자열로 정하고, Navigator의 if 문이 수단마다 계산한다. 수단이 늘면 if 문을 고쳐야 한다. */
        // TODO 단계 1: MoveStrategy를 구현하는 WalkStrategy(km * 15)와 BikeStrategy(km * 5) 클래스를 만든다
        Navigator navigator = new Navigator();

        navigator.setStrategy(new WalkStrategy());
        System.out.println("도보 예상 시간: " + navigator.estimate(4) + "분");

        navigator.setStrategy(new BikeStrategy());
        System.out.println("자전거 예상 시간: " + navigator.estimate(4) + "분");
    }
}