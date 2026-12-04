package com.ohgiraffers.section11.solid.example;

public class Checkout {

    public void showCart(int price) {
        System.out.println("장바구니 할인 금액: " + discount(price));
    }

    public void showReceipt(int price) {
        System.out.println("영수증 할인 금액: " + discount(price));
    }

    /* 할인 계산은 이 메소드 한 곳에만 있다. 할인율이 바뀌면 여기만 고친다. */
    private int discount(int price) {
        return price * 10 / 100;
    }
}