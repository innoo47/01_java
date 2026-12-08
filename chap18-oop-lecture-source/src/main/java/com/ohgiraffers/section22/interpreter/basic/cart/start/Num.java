package com.ohgiraffers.section22.interpreter.basic.cart.start;

// 이 파일은 고치지 않는다.
public class Num implements Expression {

    private int value;

    public Num(int value) {
        this.value = value;
    }

    @Override
    public int evaluate() {
        return value;
    }
}