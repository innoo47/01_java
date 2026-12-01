package com.ohgiraffers.section07.decorator.bookstore.start;

public class ExpressOption implements PriceCalculator {

    private PriceCalculator inner;

    public ExpressOption(PriceCalculator inner) {
        this.inner = inner;
    }

    @Override
    public int calculate(int price) {
        return inner.calculate(price) + 4000;
    }
}
