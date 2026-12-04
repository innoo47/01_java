package com.ohgiraffers.section12.dependency.basic.assembly.start;

public class ShippingService {

    private Logger logger;



    public ShippingService(Logger logger) {
        this.logger = logger;
    }

    public void ship() {
        logger.log("배송 접수");
    }
}