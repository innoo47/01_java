package com.ohgiraffers.section28.visitor.basic.zoo.start;

/* 방문자: 동물 종류마다 할 일을 visit 메소드 하나씩으로 정한다. */
public interface AnimalVisitor {

    void visit(Lion lion);

    void visit(Penguin penguin);
}