package com.ohgiraffers.section09.facade.basic.delivery.start;

public class CouponPay implements PayMethod {
    @Override
    public void pay(int price) {
        System.out.println("쿠폰 결제: " + price + "원");
    }
}
