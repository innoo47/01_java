package com.ohgiraffers.section24.mediator.basic.airport.start;

public class Application {

    public static void main(String[] args) {

        /* 비행기마다 다른 비행기를 모두 목록에 넣고, 착륙할 때 목록을 돌며 활주로를 묻는다. */
        Airplane a = new Airplane("KE101");
        Airplane b = new Airplane("OZ202");
        Airplane c = new Airplane("7C303");
        // TODO 단계 4: 아래 addOther 여섯 줄을 지운다

        // TODO 단계 2: 이 줄 아래에 ControlTower를 만들고 비행기 세 대를 join으로 넣는다
        ControlTower tower = new ControlTower();
        tower.join(a);
        tower.join(b);
        tower.join(c);

        a.land();
        b.land();
        c.land();
    }
}