package com.ohgiraffers.section11.solid.example;

/* 청구 금액 계산과 출력을 한 클래스가 함께 한다. 계산 규칙이 바뀌어도, 출력 모양이 바뀌어도 이 클래스를 고친다. */
public class Invoice {

    private int price;
    private int quantity;

    public Invoice(int price, int quantity) {
        this.price = price;
        this.quantity = quantity;
    }

    public void print() {
        int total = price * quantity;
        System.out.println("청구 금액: " + total);
    }
}