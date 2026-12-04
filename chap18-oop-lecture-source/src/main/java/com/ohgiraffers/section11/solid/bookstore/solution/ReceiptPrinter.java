package com.ohgiraffers.section11.solid.bookstore.solution;

public class ReceiptPrinter {

    public void print(Product product) {
        System.out.println("상품 종류: " + product.getKind());
    }
}