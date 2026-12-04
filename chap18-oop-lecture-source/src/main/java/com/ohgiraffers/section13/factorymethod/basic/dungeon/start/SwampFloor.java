package com.ohgiraffers.section13.factorymethod.basic.dungeon.start;

public class SwampFloor extends Floor {


    public SwampFloor() {
        super("늪");
    }

    @Override
    public Monster createMonster() {
        return new Frog();
    }
}
