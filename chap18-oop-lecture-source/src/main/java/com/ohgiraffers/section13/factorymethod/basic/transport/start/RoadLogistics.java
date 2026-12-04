package com.ohgiraffers.section13.factorymethod.basic.transport.start;

public class RoadLogistics extends Logistics {
    public RoadLogistics() {
        super("육로");
    }

    @Override
    public Transport createTransport() {
        return new Truck();
    }
}
