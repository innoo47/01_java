package com.ohgiraffers.section22.interpreter.basic.cart.start;

public class Application {

    public static void main(String[] args) {

        /* 5000원짜리 물건 2개에 배송비 3000원을 더하는 식을 객체로 조립한다. */
        // TODO 단계 1: Expression을 구현하는 빼기 식 클래스 Minus를 만든다
        Expression delivery = new Plus(new Times(new Num(5000), new Num(2)), new Num(3000));
        System.out.println("배송비를 더한 금액: " + delivery.evaluate());
        // TODO 단계 2: 이 줄 아래에 쿠폰 1000원을 빼는 식을 조립하고 출력한다
        Expression coupon = new Minus(new Times(new Num(5000), new Num(2)), new Num(1000));
        System.out.println("쿠폰을 뺀 금액: " + coupon.evaluate());

    }
}