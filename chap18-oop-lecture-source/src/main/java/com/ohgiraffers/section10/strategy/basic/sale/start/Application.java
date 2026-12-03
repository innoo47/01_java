package com.ohgiraffers.section10.strategy.basic.sale.start;

public class Application {

    public static void main(String[] args) {

        /* 여름 행사 할인은 잠깐만 쓰는데도 전략 클래스 파일(SummerSale)이 하나 있다. */
        Cart cart = new Cart(new NoDiscount());
        System.out.println("평소 결제: " + cart.pay(20000) + "원");

        // TODO 단계 1: 10% 할인을 람다로 적은 DiscountPolicy 변수 summer를 이 줄 아래에 만든다
        DiscountPolicy summer = price -> price * 10 / 100;
        // TODO 단계 2: new SummerSale()을 summer로 바꾼다
        cart.setPolicy(summer);
        System.out.println("행사 결제: " + cart.pay(20000) + "원");

        // TODO 단계 4: 이 줄 아래에 행사가 끝나 NoDiscount로 돌리는 줄을 넣는다
        cart.setPolicy(new NoDiscount());
        // TODO 단계 5: 그 아래에 「행사 뒤 결제」를 출력하는 줄을 넣는다
        System.out.println("행사 뒤 결제: " + cart.pay(20000) + "원");
    }
}