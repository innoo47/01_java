package com.ohgiraffers.section28.visitor.example;

public class Lion implements Animal {

    @Override
    public void accept(AnimalVisitor visitor) {
        visitor.visit(this);
    }
}