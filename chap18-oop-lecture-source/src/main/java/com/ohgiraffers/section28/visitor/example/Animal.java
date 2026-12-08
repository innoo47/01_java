package com.ohgiraffers.section28.visitor.example;

/* 동물원 동물이다. accept는 방문자 객체를 받아 그 방문자에게 자기를 넘긴다. */
public interface Animal {

    void accept(AnimalVisitor visitor);
}