package com.ohgiraffers.section04.singleton.bookstore.start;

public class ReceiptPrinter {

    public void print(Order order) {
        System.out.println("영수증 번호: BK-" + String.format("%04d", order.getOrderNo()));
    }
}