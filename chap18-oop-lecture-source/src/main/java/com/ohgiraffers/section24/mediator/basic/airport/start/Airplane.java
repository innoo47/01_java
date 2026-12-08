package com.ohgiraffers.section24.mediator.basic.airport.start;

import java.util.ArrayList;
import java.util.List;

public class Airplane {

    private String name;
    private ControlTower tower;
    // TODO 단계 5: 쓰지 않게 된 onRunway·others 필드와 isOnRunway·addOther 메소드를 지운다


    public Airplane(String name) {
        this.name = name;
    }

    public void setTower(ControlTower tower) {
        this.tower = tower;
    }

    public String getName() {
        return name;
    }


    // TODO 단계 3: land의 본문을 tower에게 맡기는 한 줄로 바꾼다
    public void land() {
        tower.requestLanding(this);
    }
}