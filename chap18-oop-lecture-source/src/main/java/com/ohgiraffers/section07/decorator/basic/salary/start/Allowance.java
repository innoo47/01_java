package com.ohgiraffers.section07.decorator.basic.salary.start;

/* 이 클래스는 고치지 않는다. 직책 수당: 감싼 금액에 200000원을 더한다. */
public class Allowance implements Pay {

    private Pay inner;

    public Allowance(Pay inner) {
        this.inner = inner;
    }

    @Override
    public int amount() {
        return inner.amount() + 200000;
    }
}