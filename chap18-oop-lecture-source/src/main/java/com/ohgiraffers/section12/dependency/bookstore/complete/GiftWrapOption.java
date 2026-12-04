package com.ohgiraffers.section12.dependency.bookstore.complete;

public class GiftWrapOption implements PriceCalculator {

    private PriceCalculator inner;

    public GiftWrapOption(PriceCalculator inner) {
        this.inner = inner;
    }

    @Override
    public int calculate(int price) {
        return inner.calculate(price) + 2000;
    }
}
