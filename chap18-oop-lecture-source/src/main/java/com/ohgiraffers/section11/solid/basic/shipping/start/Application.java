package com.ohgiraffers.section11.solid.basic.shipping.start;

public class Application {

    public static void main(String[] args) {

        /* 42000원어치를 담은 손님의 장바구니와 주문서를 보여 준다. */
        // TODO 단계 4: shippingFee 한 곳만 고쳐 무료 배송 기준을 50000원으로 바꾼다
        ShopPage page = new ShopPage();
        page.showCart(42000);
        page.showOrder(42000);
    }
}