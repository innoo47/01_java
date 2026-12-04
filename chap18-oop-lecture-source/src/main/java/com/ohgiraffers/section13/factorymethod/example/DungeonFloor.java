package com.ohgiraffers.section13.factorymethod.example;

/* 몬스터를 쓰는 일은 DungeonFloor가 맡고, 어떤 몬스터를 만들지는 팩토리 메소드 createMonster를 다시 정의한 하위 클래스가 정한다. */
public abstract class DungeonFloor {

    public abstract Monster createMonster();

    public void enter() {
        Monster monster = createMonster();
        System.out.println("입장: " + monster.getName() + " 등장");
    }

    public void respawn() {
        Monster monster = createMonster();
        System.out.println("다시 등장: " + monster.getName());
    }
}