package com.ohgiraffers.section13.factorymethod.basic.desert.start;

/* 던전의 층이다. 층에 들어가는 일은 Floor가 맡고, 어떤 몬스터를 만들지는 하위 클래스가 정한다. */
public abstract class Floor {

    private String name;

    public Floor(String name) {
        this.name = name;
    }

    /* 팩토리 메소드: 하위 클래스가 다시 정의해서 만들 몬스터를 정한다. */
    public abstract Monster createMonster();

    public void enter() {
        Monster monster = createMonster();
        System.out.println(name + " 층 입장: " + monster.getName() + " 등장");
    }
}