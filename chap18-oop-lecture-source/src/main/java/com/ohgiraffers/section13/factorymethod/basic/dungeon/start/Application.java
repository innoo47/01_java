package com.ohgiraffers.section13.factorymethod.basic.dungeon.start;

public class Application {

    public static void main(String[] args) {

        /* 층마다 다른 몬스터가 나온다. 지금은 Floor가 층 이름으로 몬스터를 고른다. */
        // TODO 단계 1: 같은 패키지에 Floor를 물려받고 독개구리를 만드는 SwampFloor 클래스를 만든다
        // TODO 단계 2: 같은 패키지에 Floor를 물려받고 눈늑대를 만드는 IceFloor 클래스를 만든다
        // TODO 단계 3: 아래 두 줄의 new Floor(…)를 new SwampFloor()와 new IceFloor()로 바꾼다
        Floor swamp = new SwampFloor();
        Floor ice = new IceFloor();

        swamp.enter();
        ice.enter();
    }
}