package com.ohgiraffers.section07.decorator.example;

public class Application2 {

    public static void main(String[] args) {

        /* 감싸는 순서가 결과를 바꾼다. 안쪽부터 계산하므로 정액 쿠폰과 정률 할인 중 무엇이 먼저인지에 따라 금액이 다르다. */
        Drink couponFirst = new DiscountDecorator(new CouponDecorator(new MilkDecorator(new Coffee())));
        Drink discountFirst = new CouponDecorator(new DiscountDecorator(new MilkDecorator(new Coffee())));

        System.out.println(couponFirst.name() + ": " + couponFirst.price());
        System.out.println(discountFirst.name() + ": " + discountFirst.price());
    }
}