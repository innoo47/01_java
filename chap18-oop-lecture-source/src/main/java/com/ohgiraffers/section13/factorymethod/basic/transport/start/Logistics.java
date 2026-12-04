package com.ohgiraffers.section13.factorymethod.basic.transport.start;

/* 운송 앱의 배송 계획이다. 지금은 경로 글자를 if로 확인해서 운송 수단을 고른다. */
// TODO 단계 4: 클래스 앞과 createTransport 앞에 abstract를 붙이고, createTransport의 몸체를 지운다
public abstract class Logistics {

    private String route;

    public Logistics(String route) {
        this.route = route;
    }

    // TODO 단계 1: 운송 수단을 고르는 if를 새 메소드 createTransport()로 옮기고, 여기서는 그 메소드를 부른다
    public void planDelivery(String item) {
        Transport transport = createTransport();
        System.out.println("[" + route + "] " + transport.move(item));
    }

    public abstract Transport createTransport();
}