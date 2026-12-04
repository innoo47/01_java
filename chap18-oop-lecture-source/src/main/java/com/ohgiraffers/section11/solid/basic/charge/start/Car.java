package com.ohgiraffers.section11.solid.basic.charge.start;

/* 주유하는 차다. 이름을 알고, refuel()로 연료를 채운다. */
public class Car implements Refillable {

    private String name;

    public Car(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String refill() {
        return "주유";
    }

    // TODO 단계 2: 선언 줄에 implements Refillable을 붙이고, "주유"를 돌려주는 refill()을 더한다
    // TODO 단계 5: 이제 부르는 곳이 없는 refuel()을 지운다

}