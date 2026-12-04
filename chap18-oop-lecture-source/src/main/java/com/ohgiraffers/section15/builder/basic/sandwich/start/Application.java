package com.ohgiraffers.section15.builder.basic.sandwich.start;

public class Application {

    public static void main(String[] args) {

        // TODO 단계 3: 주문 1을 SandwichBuilder로 만들게 바꾼다
        Sandwich order1 = new SandwichBuilder()
                .bread("허니오트")
                .size(30)
                .vegetable(true)
                .sauce("랜치")
                .build();
        // TODO 단계 4: 주문 2를 SandwichBuilder로 만들게 바꾼다
        Sandwich order2 = new SandwichBuilder()
                .bread("위트")
                .sauce("칠리")
                .build();

        System.out.println("주문 1: " + order1.describe());
        System.out.println("주문 2: " + order2.describe());
    }
}