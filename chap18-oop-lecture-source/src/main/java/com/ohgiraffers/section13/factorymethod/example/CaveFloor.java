package com.ohgiraffers.section13.factorymethod.example;

public class CaveFloor extends DungeonFloor {

    @Override
    public Monster createMonster() {
        return new Bat();
    }
}