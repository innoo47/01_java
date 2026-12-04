package com.ohgiraffers.section12.dependency.basic.assembly.start;

public class Application {

    public static void main(String[] args) {

        /* 세 서비스가 각자 안에서 new Logger()를 한다. 기록 객체가 서비스 수만큼 생긴다. */
        // TODO 단계 1: 세 서비스에 Logger를 받는 생성자를 하나씩 더 만든다(PaymentService(Logger logger) 모양)
        // TODO 단계 2: main 맨 앞에서 Logger를 하나 만들고, 세 서비스에 생성자로 넘긴다
        Logger logger = new Logger();
        PaymentService payment = new PaymentService(logger);
        ShippingService shipping = new ShippingService(logger);
        ReviewService review = new ReviewService(logger);

        payment.pay();
        shipping.ship();
        review.ask();
        // TODO 단계 3: 세 서비스에서 쓰지 않게 된 기본 생성자를 지운다
        System.out.println("기록 객체 수: " + Logger.getCreatedCount());
    }
}