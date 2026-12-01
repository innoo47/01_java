package com.ohgiraffers.section07.decorator.basic.inheritance.start;

import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {

        /* 메뉴에 휘핑(+700원) 옵션을 더하려 한다. 휘핑은 지금 있는 모든 메뉴에 올릴 수 있어야 한다. */
        // TODO 단계 1: 같은 패키지에 Coffee를 상속해 휘핑을 더하는 WhipCoffee를 만든다
        // TODO 단계 2: MilkCoffee, SyrupCoffee, MilkSyrupCoffee에 휘핑을 더하는 클래스를 하나씩 만든다
        List<Coffee> menu = new ArrayList<>();
        menu.add(new Coffee());
        menu.add(new MilkCoffee());
        menu.add(new SyrupCoffee());
        menu.add(new MilkSyrupCoffee());
        // TODO 단계 3: 새로 만든 네 클래스를 메뉴에 더한다
        menu.add(new WhipCoffee());
        menu.add(new MilkWhipCoffee());
        menu.add(new MilkSyrupWhipCoffee());
        menu.add(new SyrupWhipCoffee());

        for (Coffee coffee : menu) {
            System.out.println(coffee.name() + ": " + coffee.price());
        }
        System.out.println("클래스 수: " + menu.size());
    }
}