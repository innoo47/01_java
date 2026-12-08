package com.ohgiraffers.section28.visitor.basic.zoo.start;

// 이 파일은 고치지 않는다.
public class Penguin implements Animal {

    @Override
    public void accept(AnimalVisitor visitor) {
        visitor.visit(this);
    }
}