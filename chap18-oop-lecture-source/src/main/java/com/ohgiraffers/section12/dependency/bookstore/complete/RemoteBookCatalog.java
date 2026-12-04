package com.ohgiraffers.section12.dependency.bookstore.complete;

import java.util.ArrayList;
import java.util.List;

public class RemoteBookCatalog implements BookFinder {

    private List<Product> products = new ArrayList<>();
    private int callCount = 0;

    public RemoteBookCatalog() {
        products.add(new Book("자바 설계 입문", 18000, 10));
        products.add(new Book("알고리즘 첫걸음", 22000, 3));
        products.add(new Book("테스트 주도 연습", 25000, 5));
        products.add(new EBook("클린 코드 읽기", 15000));
    }

    @Override
    public Product findByTitle(String title) {
        callCount++;
        for (Product product : products) {
            if (product.getTitle().equals(title)) {
                return product;
            }
        }
        return null;
    }

    public int getCallCount() {
        return callCount;
    }
}
