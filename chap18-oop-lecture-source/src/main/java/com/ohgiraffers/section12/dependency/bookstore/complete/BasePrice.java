package com.ohgiraffers.section12.dependency.bookstore.complete;

public class BasePrice implements PriceCalculator {

    @Override
    public int calculate(int price) {
        return price;
    }
}
