package com.ohgiraffers.section09.facade.basic.delivery.start;

/* 파사드: 배달 주문의 단계(결제 → 조리 → 배달)를 차례로 부른다. 결제 수단마다 if가 붙어 있다. */
public class DeliveryFacade {

    private Kitchen kitchen = new Kitchen();
    private Rider rider = new Rider();

    // TODO 단계 4: 쓰는 곳이 없어진 이 메소드를 지운다


    // TODO 단계 2: 결제 수단 객체를 받는 order(String menu, int price, PayMethod payMethod) 메소드를 더한다
    public void order(String menu, int price, PayMethod payMethod) {
        payMethod.pay(price);
        kitchen.cook(menu);
        rider.assign(menu);
    }
}