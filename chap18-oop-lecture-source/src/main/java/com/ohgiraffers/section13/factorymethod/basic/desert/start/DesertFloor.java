package com.ohgiraffers.section13.factorymethod.basic.desert.start;

public class DesertFloor extends Floor {


    public DesertFloor() {
        super("사막");
    }

    @Override
    public Monster createMonster() {
        return new Scorpion();
    }
}
