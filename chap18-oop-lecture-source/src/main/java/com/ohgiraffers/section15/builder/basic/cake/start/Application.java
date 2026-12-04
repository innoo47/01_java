package com.ohgiraffers.section15.builder.basic.cake.start;

public class Application {

    public static void main(String[] args) {

        order("주문 1", new CakeBuilder().flavor("초코").size(2).message("생일 축하해"));
        order("주문 2", new CakeBuilder().size(1));
        // TODO 단계 3: 맛만 고른 주문 3을 더한다
        order("주문3", new CakeBuilder().flavor("딸기"));
    }

    /* 빌더로 케이크를 만들어 출력한다. build가 예외를 던지면 catch가 받아 실패 이유를 출력한다. */
    public static void order(String name, CakeBuilder builder) {
        try {
            Cake cake = builder.build();
            System.out.println(name + ": " + cake.describe());
        } catch (IllegalStateException e) {
            System.out.println(name + " 실패: " + e.getMessage());
        }
    }
}