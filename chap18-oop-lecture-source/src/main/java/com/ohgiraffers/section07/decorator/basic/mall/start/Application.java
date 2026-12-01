package com.ohgiraffers.section07.decorator.basic.mall.start;

public class Application {

    public static void main(String[] args) {

        /* 상품 금액에 할인, 쿠폰, 배송비를 감싸는 순서에 따라 결제 금액이 어떻게 달라지는지 본다. */
        Price item = new ItemPrice();
        System.out.println("상품 금액: " + item.amount());

        // TODO 단계 2: 문제의 주문 A와 주문 B를 만들어 출력한다
        Price orderA = new ShippingFee(new PercentOff(new CouponOff(new ItemPrice())));
        Price orderB = new PercentOff(new ShippingFee(new CouponOff(new ItemPrice())));
        System.out.println("주문 A: " + orderA.amount());
        System.out.println("주문 B: " + orderB.amount());
        // TODO 단계 3: 가게 규칙에 맞는 주문 C를 만들어 출력한다
        Price orderC = new ShippingFee(new CouponOff(new PercentOff(new ItemPrice())));
        System.out.println("주문 C: " + orderC.amount());
    }
}