package com.ohgiraffers.section11.solid.bookstore.start;

public class ReceiptPrinter {

    public void print(Book book) {
        if (book instanceof EBook) {
            System.out.println("상품 종류: 전자책");
        } else {
            System.out.println("상품 종류: 종이책");
        }
    }
}