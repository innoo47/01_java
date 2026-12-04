package com.ohgiraffers.section11.solid.example;

import java.util.ArrayList;
import java.util.List;

public class Application4 {

    public static void main(String[] args) {

        /*
         * 리스코프 치환 원칙(LSP)
         *     하위 타입은 상위 타입 자리에 넣어도 그대로 동작해야 한다.
         *     날 수 없는 펭귄에게 fly()를 물려주지 않고, 두 클래스가 Mover를 각자 구현한다.
         * */
        List<Mover> movers = new ArrayList<>();
        movers.add(new Sparrow());
        movers.add(new SwimmingPenguin());

        for (Mover mover : movers) {
            System.out.println(mover.name() + " 이동: " + mover.move());
        }
    }
}