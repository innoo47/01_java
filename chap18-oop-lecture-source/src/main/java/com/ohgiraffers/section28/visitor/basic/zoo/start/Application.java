package com.ohgiraffers.section28.visitor.basic.zoo.start;

import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {

        /* 먹이 기능은 FeedVisitor에 있다. 새 기능(건강 검진)을 더해도 동물 클래스는 열지 않는다. */
        // TODO 단계 1: AnimalVisitor를 구현하는 CheckupVisitor 클래스를 만든다
        List<Animal> animals = new ArrayList<>();
        animals.add(new Lion());
        animals.add(new Penguin());

        AnimalVisitor feed = new FeedVisitor();
        for (Animal animal : animals) {
            animal.accept(feed);
        }
        // TODO 단계 2: 이 줄 아래에 건강 검진 방문자를 만들고 동물마다 accept에 넘기는 줄을 넣는다
        AnimalVisitor checkup = new CheckupVisitor();
        for (Animal animal : animals) {
            animal.accept(checkup);
        }
    }
}