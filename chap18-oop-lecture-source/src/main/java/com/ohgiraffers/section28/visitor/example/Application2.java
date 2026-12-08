package com.ohgiraffers.section28.visitor.example;

import java.util.ArrayList;
import java.util.List;

public class Application2 {

    public static void main(String[] args) {

        /* 방문자: 먹이 기능은 FeedVisitor 한 클래스에 있다. 동물은 accept로 방문자를 받기만 한다. */
        List<Animal> animals = new ArrayList<>();
        animals.add(new Lion());
        animals.add(new Penguin());

        AnimalVisitor feed = new FeedVisitor();
        for (Animal animal : animals) {
            animal.accept(feed);
        }
    }
}