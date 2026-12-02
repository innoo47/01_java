package com.ohgiraffers.section09.facade.basic.delivery.start;

public class PointPay implements PayMethod {
    @Override
    public void pay(int point) {
        System.out.println("포인트 결제: " + point + "점");
    }
}
