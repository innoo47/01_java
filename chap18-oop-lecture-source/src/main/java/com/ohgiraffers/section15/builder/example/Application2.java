package com.ohgiraffers.section15.builder.example;

public class Application2 {

    public static void main(String[] args) {

        /*
         * 빌더 패턴: 값마다 이름이 붙은 메소드로 넣고, 마지막에 build를 불러 객체를 만든다.
         * */
        Sandwich order1 = new SandwichBuilder()
                .bread("호밀")
                .cheese(true)
                .sauce("머스터드")
                .quantity(2)
                .build();
        Sandwich order2 = new SandwichBuilder()
                .quantity(2)
                .sauce("머스터드")
                .cheese(true)
                .bread("호밀")
                .build();   // 부르는 순서를 바꿨다

        System.out.println("주문 1: " + order1.describe());
        System.out.println("주문 2: " + order2.describe());
    }
}