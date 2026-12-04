package com.ohgiraffers.section11.solid.bookstore.solution;

public interface Product {

    int getPrice();

    boolean canSell(int quantity);

    void sell(int quantity);

    boolean needsShipping();

    String getKind();
}