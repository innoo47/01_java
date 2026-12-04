package com.ohgiraffers.section11.solid.basic.shipping.start;

/* 배송비 계산이 두 메소드에 똑같이 있다. 무료 배송 기준이 바뀌면 두 곳을 고쳐야 한다. */
public class ShopPage {

    public void showCart(int amount) {
        // TODO 단계 2: 아래 배송비 계산 네 줄 대신 shippingFee(amount)를 부른다
        int fee = shippingFee(amount);
        System.out.println("장바구니 배송비: " + fee);
    }

    public void showOrder(int amount) {
        // TODO 단계 3: 아래 배송비 계산 네 줄 대신 shippingFee(amount)를 부른다
        int  fee = shippingFee(amount);
        System.out.println("주문서 배송비: " + fee + " (결제 금액 " + (amount + fee) + ")");
    }

    // TODO 단계 1: 금액을 받아 배송비를 돌려주는 private int shippingFee(int amount)를 만든다
    private int shippingFee(int amount) {
        int fee = 3000;
        if (amount >= 50000) {
            fee = 0;
        }
        return fee;
    }
}