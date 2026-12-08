package com.ohgiraffers.section28.visitor.example;

public class Penguin implements Animal {

    @Override
    public void accept(AnimalVisitor visitor) {
        visitor.visit(this);
    }
}