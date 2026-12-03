package com.ohgiraffers.section10.strategy.basic.routelambda.start;

public class Application {

    public static void main(String[] args) {

        /* 실행 중에 setStrategy로 이동 수단을 바꿔 끼운다. */
        Navigator navigator = new Navigator();

        navigator.setStrategy(new WalkStrategy());
        System.out.println("도보 예상 시간: " + navigator.estimate(4) + "분");

        navigator.setStrategy(new BikeStrategy());
        System.out.println("자전거 예상 시간: " + navigator.estimate(4) + "분");

        MoveStrategy taxi = km -> km * 2 + 2;
        navigator.setStrategy(taxi);
        System.out.println("택시 예상 시간: " + navigator.estimate(4) + "분");
    }
}