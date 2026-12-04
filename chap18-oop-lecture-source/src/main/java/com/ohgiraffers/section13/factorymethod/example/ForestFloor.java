package com.ohgiraffers.section13.factorymethod.example;

public class ForestFloor extends DungeonFloor {

    @Override
    public Monster createMonster() {
        return new Slime();
    }
}