package com.ohgiraffers.section07.decorator.basic.tea.start;

public class Application {

    public static void main(String[] args) {

        /* 밀크티 토핑에 치즈폼(+1000원)을 더한다. MilkTea와 지금 있는 토핑 클래스는 고치지 않는다. */
        // TODO 단계 1: Tea를 구현하고 감싼 음료에 " + 치즈폼"과 1000원을 더하는 CheeseFoamTopping을 만든다
        Tea plain = new MilkTea();
        Tea pearl = new PearlTopping(new MilkTea());
        Tea pearlJelly = new JellyTopping(new PearlTopping(new MilkTea()));

        System.out.println(plain.name() + ": " + plain.price());
        System.out.println(pearl.name() + ": " + pearl.price());
        System.out.println(pearlJelly.name() + ": " + pearlJelly.price());

        // TODO 단계 2: 펄과 젤리를 올린 밀크티를 CheeseFoamTopping으로 한 번 더 감싼 변수 full을 만들어 출력한다
        Tea full = new CheeseFoamTopping(new JellyTopping(new MilkTea()));
        System.out.println(full.name() + ": " + full.price());

        // TODO 단계 3: 밀크티에 치즈폼만 올린 변수 cheese를 만들어 출력한다
        Tea cheese = new CheeseFoamTopping(new MilkTea());
        System.out.println(cheese.name() + ": " + cheese.price());
    }
}