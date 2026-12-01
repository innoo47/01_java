package com.ohgiraffers.section07.decorator.example;

public class Application1 {

    public static void main(String[] args) {

        /*
         * 데코레이터 패턴
         *     같은 인터페이스를 구현한 객체로 감쌀 때마다 기능을 하나씩 더한다.
         *     옵션이 늘어도 옵션마다 클래스 하나만 만들고, 조합은 감싸는 코드로 만든다.
         * */
        Drink coffee = new Coffee();
        Drink milkCoffee = new MilkDecorator(new Coffee());
        Drink doubleSyrupCoffee = new SyrupDecorator(new SyrupDecorator(new Coffee()));
        Drink milkSyrupCoffee = new SyrupDecorator(new MilkDecorator(new Coffee()));

        System.out.println(coffee.name() + ": " + coffee.price());
        System.out.println(milkCoffee.name() + ": " + milkCoffee.price());
        System.out.println(doubleSyrupCoffee.name() + ": " + doubleSyrupCoffee.price());
        System.out.println(milkSyrupCoffee.name() + ": " + milkSyrupCoffee.price());
    }
}