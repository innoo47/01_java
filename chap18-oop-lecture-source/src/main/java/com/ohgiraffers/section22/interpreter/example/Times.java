package com.ohgiraffers.section22.interpreter.example;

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