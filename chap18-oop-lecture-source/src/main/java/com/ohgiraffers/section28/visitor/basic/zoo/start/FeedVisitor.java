package com.ohgiraffers.section28.visitor.basic.zoo.start;

public class FeedVisitor implements AnimalVisitor {

    @Override
    public void visit(Lion lion) {
        System.out.println("사자 먹이: 고기 5kg");
    }

    @Override
    public void visit(Penguin penguin) {
        System.out.println("펭귄 먹이: 생선 2kg");
    }
}