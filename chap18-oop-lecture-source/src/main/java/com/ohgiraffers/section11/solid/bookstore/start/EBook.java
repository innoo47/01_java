package com.ohgiraffers.section11.solid.bookstore.start;

public class EBook extends Book {

    public EBook(String title, int price) {
        super(title, price, 0);
    }

    @Override
    public void setStock(int stock) {
        throw new UnsupportedOperationException("전자책은 재고가 없습니다");
    }
}