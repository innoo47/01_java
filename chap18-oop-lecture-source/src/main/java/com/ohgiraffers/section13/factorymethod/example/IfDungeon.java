package com.ohgiraffers.section13.factorymethod.example;

/* 팩토리 메소드를 쓰기 전: 몬스터를 만드는 곳마다 층 이름을 if로 확인하고 new를 부른다. */
public class IfDungeon {

    public void enter(String floor) {
        Monster monster;
        if (floor.equals("숲")) {
            monster = new Slime();
        } else {
            monster = new Bat();
        }
        System.out.println("입장: " + monster.getName() + " 등장");
    }

    public void respawn(String floor) {
        Monster monster;
        if (floor.equals("숲")) {
            monster = new Slime();
        } else {
            monster = new Bat();
        }
        System.out.println("다시 등장: " + monster.getName());
    }
}