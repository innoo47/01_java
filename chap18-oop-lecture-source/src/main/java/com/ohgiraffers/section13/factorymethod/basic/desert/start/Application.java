package com.ohgiraffers.section13.factorymethod.basic.desert.start;

public class Application {

    public static void main(String[] args) {

        /* 층마다 다른 몬스터가 나온다. 어떤 몬스터를 만들지는 층 하위 클래스가 정한다. */
        // TODO 단계 1: 같은 패키지에 Monster를 구현하고 이름이 모래 전갈인 Scorpion 클래스를 만든다
        // TODO 단계 2: 같은 패키지에 Floor를 물려받고 모래 전갈을 만드는 DesertFloor 클래스를 만든다
        Floor swamp = new SwampFloor();
        Floor ice = new IceFloor();
        Floor desert = new DesertFloor();

        swamp.enter();
        ice.enter();
        // TODO 단계 3: 이 줄 아래에 사막 층 객체를 만드는 줄과 그 객체의 enter를 부르는 줄을 넣는다
        desert.enter();

    }
}