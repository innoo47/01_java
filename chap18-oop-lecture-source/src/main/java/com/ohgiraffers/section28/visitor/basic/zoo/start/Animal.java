package com.ohgiraffers.section28.visitor.basic.zoo.start;

// 이 파일은 고치지 않는다.
public interface Animal {

    void accept(AnimalVisitor visitor);
}