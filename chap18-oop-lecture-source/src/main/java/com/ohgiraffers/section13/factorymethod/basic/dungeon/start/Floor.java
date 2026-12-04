package com.ohgiraffers.section13.factorymethod.basic.dungeon.start;

/* 던전의 층이다. 지금은 층 이름을 if로 확인해서 만들 몬스터를 고른다. */
public abstract class Floor {

    private String name;

    public Floor(String name) {
        this.name = name;
    }

    // TODO 단계 4: 몸체를 지우고 하위 클래스가 다시 정의할 abstract 메소드로 바꾼다. 클래스 앞에도 abstract를 붙인다
    public abstract Monster createMonster();

    public void enter() {
        Monster monster = createMonster();
        System.out.println(name + " 층 입장: " + monster.getName() + " 등장");
    }
}