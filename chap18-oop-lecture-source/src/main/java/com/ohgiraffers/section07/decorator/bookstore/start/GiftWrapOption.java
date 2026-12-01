package com.ohgiraffers.section07.decorator.bookstore.start;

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
