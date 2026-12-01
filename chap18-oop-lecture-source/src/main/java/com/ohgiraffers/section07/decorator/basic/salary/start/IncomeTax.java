package com.ohgiraffers.section07.decorator.basic.salary.start;

/* 이 클래스는 고치지 않는다. 세금 3%: 감싼 금액에서 3%를 뺀다. */
public class IncomeTax implements Pay {

    private Pay inner;

    public IncomeTax(Pay inner) {
        this.inner = inner;
    }

    @Override
    public int amount() {
        return inner.amount() * 97 / 100;
    }
}