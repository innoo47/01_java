package com.ohgiraffers.section13.factorymethod.basic.dungeon.start;

public class IceFloor extends Floor {

    public IceFloor() {
        super("얼음");
    }

    @Override
    public Monster createMonster() {
        return new Wolf();
    }
}
