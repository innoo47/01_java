package com.ohgiraffers.section07.decorator.bookstore.start;

public class PointOption implements PriceCalculator {
    private PriceCalculator inner;

    public PointOption(PriceCalculator inner) {
        this.inner = inner;
    }

    @Override
    public int calculate(int price) {
        return inner.calculate(price) - 1000;
    }
}
