package com.ohgiraffers.section07.decorator.basic.salary.start;

public class MealAllowance implements Pay {

    private Pay inner;

    public MealAllowance(Pay inner) {
        this.inner = inner;
    }

    @Override
    public int amount() {
        return inner.amount() + 100000;
    }
}
