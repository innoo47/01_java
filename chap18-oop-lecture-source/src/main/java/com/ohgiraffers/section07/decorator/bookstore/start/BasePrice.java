package com.ohgiraffers.section07.decorator.bookstore.start;

public class BasePrice implements PriceCalculator {

    @Override
    public int calculate(int price) {
        return price;
    }
}
