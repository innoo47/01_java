package com.ohgiraffers.section07.decorator.basic.mall.start;

/* 이 클래스는 고치지 않는다. 상품 금액 20000원이다. */
public class ItemPrice implements Price {

    @Override
    public int amount() {
        return 20000;
    }
}