package com.ohgiraffers.section13.factorymethod.basic.transport.start;

public class SeaLogistics extends Logistics {
    public SeaLogistics() {
        super("해상");
    }

    @Override
    public Transport createTransport() {
        return new Ship();
    }
}
