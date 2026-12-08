package com.ohgiraffers.section22.interpreter.example;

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