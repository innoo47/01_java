package com.ohgiraffers.section12.dependency.bookstore.complete;

public interface Product {

    String getTitle();

    int getPrice();

    boolean canSell(int quantity);

    void sell(int quantity);

    boolean needsShipping();
}
