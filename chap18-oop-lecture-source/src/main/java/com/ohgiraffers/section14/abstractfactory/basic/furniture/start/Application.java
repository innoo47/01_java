package com.ohgiraffers.section14.abstractfactory.basic.furniture.start;

public class Application {

    public static void main(String[] args) {

        // TODO 단계 1: 같은 패키지에 createChair()와 createDesk()를 가진 FurnitureFactory 인터페이스를 만든다
        // TODO 단계 2: 같은 패키지에 FurnitureFactory를 구현하고 원목 의자와 원목 책상을 만드는 WoodFurnitureFactory 클래스를 만든다
        // TODO 단계 3: 같은 패키지에 FurnitureFactory를 구현하고 철제 의자와 철제 책상을 만드는 MetalFurnitureFactory 클래스를 만든다
        Showroom wood = new Showroom(new WoodFurnitureFactory());
        Showroom metal = new Showroom(new MetalFurnitureFactory());

        wood.show("원목 세트");
        metal.show("철제 세트");
    }
}