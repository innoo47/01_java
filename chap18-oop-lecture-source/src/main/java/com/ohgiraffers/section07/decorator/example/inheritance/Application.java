package com.ohgiraffers.section07.decorator.example.inheritance;

import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {

        /*
         * 상속으로 옵션을 조합할 때의 문제
         *     옵션 조합마다 하위 클래스가 하나씩 필요하다. 옵션이 두 개(우유, 시럽)면 기본 커피까지 클래스가 4개다.
         *     옵션을 하나 더하면 지금까지의 조합마다 새 클래스가 생긴다.
         * */
        List<Coffee> menu = new ArrayList<>();
        menu.add(new Coffee());
        menu.add(new MilkCoffee());
        menu.add(new SyrupCoffee());
        menu.add(new MilkSyrupCoffee());

        for (Coffee coffee : menu) {
            System.out.println(coffee.name() + ": " + coffee.price());
        }
        System.out.println("클래스 수: " + menu.size());
    }
}