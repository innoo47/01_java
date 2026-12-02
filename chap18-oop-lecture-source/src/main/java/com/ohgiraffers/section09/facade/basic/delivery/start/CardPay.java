package com.ohgiraffers.section09.facade.basic.delivery.start;

/* 결제 수단 클래스의 예로 미리 넣어 둔 카드 결제다. 이 파일은 고치지 않는다. */
public class CardPay implements PayMethod {

    @Override
    public void pay(int price) {
        System.out.println("카드 결제: " + price + "원");
    }
}