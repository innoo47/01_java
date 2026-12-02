package com.ohgiraffers.section09.facade.basic.delivery.start;

/* 결제 수단 인터페이스: 금액을 받아 결제한다. 이 파일은 그대로 쓴다. */
public interface PayMethod {

    void pay(int price);
}