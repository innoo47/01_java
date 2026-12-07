package com.ohgiraffers.section14.abstractfactory.basic.furniture.start;

public class Showroom {

    private FurnitureFactory factory;

    // TODO 단계 4: 생성자가 세트 글자 대신 FurnitureFactory 객체를 받게 하고, show가 받은 팩토리에게 의자와 책상을 만들게 한다
    public Showroom(FurnitureFactory factory) {
        this.factory = factory;
    }

    public void show(String label) {
        Chair chair = factory.createChair();
        Desk desk = factory.createDesk();
        System.out.println(label + ": " + chair.describe() + " · " + desk.describe());
    }
}