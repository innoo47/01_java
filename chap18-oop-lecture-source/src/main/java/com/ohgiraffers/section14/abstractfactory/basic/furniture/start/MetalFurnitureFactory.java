package com.ohgiraffers.section14.abstractfactory.basic.furniture.start;

public class MetalFurnitureFactory implements FurnitureFactory {
    @Override
    public Chair createChair() {
        return new MetalChair();
    }

    @Override
    public Desk createDesk() {
        return new MetalDesk();
    }
}
