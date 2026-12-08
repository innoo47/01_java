package com.ohgiraffers.section28.visitor.basic.zoo.start;

public class CheckupVisitor implements AnimalVisitor {
    @Override
    public void visit(Lion lion) {
        System.out.println("사자 검진: 이빨 확인");
    }

    @Override
    public void visit(Penguin penguin) {
        System.out.println("펭귄 검진: 깃털 확인");
    }
}
