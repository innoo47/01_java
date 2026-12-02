package com.ohgiraffers.section09.facade.basic.delivery.start;

public class Application {

    public static void main(String[] args) {

        /* 결제 수단을 글자로 넘긴다. 결제 수단이 늘면 DeliveryFacade의 if를 고쳐야 한다. */
        // TODO 단계 1: CardPay와 같은 모양으로 「포인트 결제: N점」을 출력하는 PointPay 클래스를 만든다
        DeliveryFacade delivery = new DeliveryFacade();

        // TODO 단계 3: "카드"를 new CardPay()로, "포인트"를 new PointPay()로 바꾼다
        delivery.order("김치볶음밥", 9000, new CardPay());
        delivery.order("떡볶이", 7000, new PointPay());

        // TODO 단계 5: PayMethod를 구현하고 금액에서 3000원을 뺀 값으로 「쿠폰 결제: N원」을 출력하는 CouponPay 클래스를 만든다
        // TODO 단계 6: CouponPay로 김밥 5000원을 주문하는 줄을 넣는다
        delivery.order("김밥", 5000, new CouponPay());
    }
}