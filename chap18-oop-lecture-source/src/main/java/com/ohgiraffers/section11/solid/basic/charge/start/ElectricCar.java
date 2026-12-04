package com.ohgiraffers.section11.solid.basic.charge.start;

/* 전기차도 차라서 Car를 상속했지만 주유할 수 없다. */
public class ElectricCar implements Refillable {

    private String name;

    // TODO 단계 3: Car를 상속하지 않고 Refillable을 구현하는 클래스로 다시 쓴다(refill()은 "충전"을 돌려준다)
    public ElectricCar(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String refill() {
        return "충전";
    }
}