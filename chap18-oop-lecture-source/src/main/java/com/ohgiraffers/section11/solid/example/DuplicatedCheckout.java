package com.ohgiraffers.section11.solid.example;

/* 회원 할인(10%) 계산이 두 메소드에 따로 있다. 할인율이 바뀌면 두 곳을 고쳐야 한다. */
public class DuplicatedCheckout {

    public void showCart(int price) {
        int discount = price * 10 / 100;
        System.out.println("장바구니 할인 금액: " + discount);
    }

    public void showReceipt(int price) {
        int discount = price * 10 / 100;
        System.out.println("영수증 할인 금액: " + discount);
    }
}