package com.ohgiraffers.section07.decorator.basic.pizza.start;

import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {

        /* 베이컨 금액을 3000원에서 3500원으로 올렸다. 그런데 치즈 베이컨 피자의 금액이 맞지 않는다. */
        // TODO 단계 3: 베이컨 금액이 3000원으로 남아 있는 클래스를 고친다
        List<Pizza> menu = new ArrayList<>();
        menu.add(new Pizza());
        menu.add(new CheesePizza());
        menu.add(new BaconPizza());
        menu.add(new CheeseBaconPizza());

        for (Pizza pizza : menu) {
            System.out.println(pizza.name() + ": " + pizza.price());
        }
    }
}