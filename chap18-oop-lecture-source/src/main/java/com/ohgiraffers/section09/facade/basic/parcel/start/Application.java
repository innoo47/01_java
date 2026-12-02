package com.ohgiraffers.section09.facade.basic.parcel.start;

public class Application {

    public static void main(String[] args) {

        /* 택배 두 개를 보낸다. 이 파일은 고치지 않는다. */
        ShippingFacade shipping = new ShippingFacade();
        shipping.send(new Parcel("이불", 8));
        shipping.send(new Parcel("책", 2));
    }
}