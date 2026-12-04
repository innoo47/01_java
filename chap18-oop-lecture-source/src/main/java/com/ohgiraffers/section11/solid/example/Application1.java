package com.ohgiraffers.section11.solid.example;

public class Application1 {

    public static void main(String[] args) {

        /* 계산과 출력을 함께 하는 Invoice: 바뀌는 이유가 둘이다. */
        Invoice invoice = new Invoice(10000, 5);
        invoice.print();
    }
}