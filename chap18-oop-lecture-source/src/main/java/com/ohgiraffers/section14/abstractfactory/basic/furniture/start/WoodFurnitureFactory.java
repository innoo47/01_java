package com.ohgiraffers.section14.abstractfactory.basic.furniture.start;

public class WoodFurnitureFactory implements FurnitureFactory {
    @Override
    public Chair createChair() {
        return new WoodChair();
    }

    @Override
    public Desk createDesk() {
        return new WoodDesk();
    }
}
