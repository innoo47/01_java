package com.ohgiraffers.section15.builder.basic.toast.start;

public class Application {

    public static void main(String[] args) {

        Sandwich order1 = new SandwichBuilder().bread("허니오트").size(30).vegetable(true).sauce("랜치").build();
        Sandwich order2 = new SandwichBuilder().bread("위트").sauce("칠리").build();
        Sandwich order3 = new SandwichBuilder()
                .bread("호밀")
                .size(30)
                .vegetable(true)
                .sauce("머스터드")
                .toasted(true)
                .build();

        System.out.println("주문 1: " + order1.describe());
        System.out.println("주문 2: " + order2.describe());
        System.out.println("주문 3: " + order3.describe());
    }
}