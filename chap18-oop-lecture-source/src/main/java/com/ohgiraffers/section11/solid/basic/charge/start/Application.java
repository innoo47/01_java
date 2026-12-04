package com.ohgiraffers.section11.solid.basic.charge.start;

import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {

        /* 차 세 대에 차례로 연료를 채운다. Car 자리에 ElectricCar를 넣으면 refuel()이 예외를 던진다. */
        // TODO 단계 1: 같은 패키지에 String getName()과 String refill()을 가진 인터페이스 Refillable을 만든다
        List<Refillable> cars = new ArrayList<>();
        cars.add(new Car("승용차 1호"));
        cars.add(new Car("승합차 2호"));
        cars.add(new ElectricCar("전기차 3호"));

        // TODO 단계 4: 반복문 안의 try-catch를 걷어 내고 출력 한 줄만 남긴다
        for (Refillable car : cars) {
            System.out.println(car.getName() + ": " + car.refill());
        }
    }
}