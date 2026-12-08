package com.ohgiraffers.section22.interpreter.basic.cart.start;

// 이 파일은 고치지 않는다.
public class Times implements Expression {

    private Expression left;
    private Expression right;

    public Times(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int evaluate() {
        return left.evaluate() * right.evaluate();
    }
}