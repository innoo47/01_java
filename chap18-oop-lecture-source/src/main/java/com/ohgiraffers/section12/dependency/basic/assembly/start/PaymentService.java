package com.ohgiraffers.section12.dependency.basic.assembly.start;

public class PaymentService {

    private Logger logger;



    public PaymentService(Logger logger) {
        this.logger = logger;
    }

    public void pay() {
        logger.log("결제 완료");
    }
}