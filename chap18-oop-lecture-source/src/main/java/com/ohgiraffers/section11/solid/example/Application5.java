package com.ohgiraffers.section11.solid.example;

public class Application5 {

    public static void main(String[] args) {

        /* 같은 계산이 두 곳에 있던 DuplicatedCheckout을, 계산 메소드 하나를 두 곳이 부르는 Checkout으로 정리했다. 결과는 같다. */
        DuplicatedCheckout before = new DuplicatedCheckout();
        before.showCart(18000);
        before.showReceipt(18000);

        Checkout after = new Checkout();
        after.showCart(18000);
        after.showReceipt(18000);
    }
}